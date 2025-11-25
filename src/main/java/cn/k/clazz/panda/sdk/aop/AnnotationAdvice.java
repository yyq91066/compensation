package cn.k.clazz.panda.sdk.aop;

import cn.k.clazz.panda.sdk.annotation.Compensation;
import cn.k.clazz.panda.sdk.annotation.CompensationInfo;
import cn.k.clazz.panda.sdk.annotation.WithResultInfo;
import cn.k.clazz.panda.sdk.annotation.WithResultListInfo;
import cn.k.clazz.panda.sdk.api.Policy;
import cn.k.clazz.panda.sdk.dto.CompensationEntity;
import cn.k.clazz.panda.sdk.support.*;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.serializer.SerializerFeature;
import org.aopalliance.intercept.MethodInvocation;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.IntroductionInterceptor;
import org.springframework.util.ConcurrentReferenceHashMap;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 注解通知 具体在做什么
 */
public class AnnotationAdvice implements IntroductionInterceptor {

    private ConcurrentReferenceHashMap<Object, ConcurrentHashMap<Method, CompensationInfo>> targetCache = new ConcurrentReferenceHashMap<>();

    private static final CompensationInfo NULL_COMPENSATION_INFO = new CompensationInfo();

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    @Override
    public Object invoke(MethodInvocation methodInvocation) throws Throwable {

        CompensationInfo compensationInfo = getCompensationInfo(methodInvocation.getThis(), methodInvocation.getMethod());
        if (compensationInfo != null && compensationInfo.getOpen()){
            if (CallBackContext.get() != null && CallBackContext.get()){
                return methodInvocation.proceed();
            }
            logger.info("补偿数据入参:{}", JSON.toJSONString(methodInvocation.getArguments(), SerializerFeature.WriteMapNullValue));
            Throwable throwable = null;
            Object result = null;
            try{
                result = methodInvocation.proceed();
            }catch (InvocationTargetException e){
                throwable = e.getTargetException();
            }catch (Exception e){
                throwable = e;
            }catch (Throwable e){
                throwable = e;
            }

            List<Policy> policyList = new ArrayList<>();
            policyList.add(new BasedExceptionPolicy(compensationInfo.getWithExceptionInfo(),throwable));
            policyList.add(new BasedResultPolicy(compensationInfo.getWithResultInfo(),result));
            WithResultListInfo withResultListInfo = compensationInfo.getWithResultListInfo();
            List<WithResultInfo> withResultInfoList = withResultListInfo.getWithResultInfoList();
            for (WithResultInfo withResultInfo : withResultInfoList){
                policyList.add(new BasedResultPolicy(withResultInfo,result));
            }
            CompensationEntity compensationEntity =
                    new CompensationEntity(compensationInfo.getSystemCode(),
                            compensationInfo.getCode(),
                            compensationInfo.getName(),
                            compensationInfo.getGroup(),
                            compensationInfo.getErrorTag(),
                            compensationInfo.getErrorMessage(),
                            compensationInfo.getLimit(),
                            compensationInfo.getLogKeepDays(),
                            compensationInfo.getGapTime(),
                            compensationInfo.getGapTimeUnit(),
                            compensationInfo.getGapPolicy().getCode(),
                            JSON.toJSONString(methodInvocation.getArguments(), SerializerFeature.WriteMapNullValue)
                            );
            ActionPolicy<CompensationEntity> actionPolicy = new ActionPolicy<>(new SendDataAction(), policyList);
            actionPolicy.matchOneOfPolicies(compensationEntity);
            if (throwable != null && compensationInfo.getWithExceptionInfo().getThrowExceptionTag()){
                throw throwable;
            }
            return result;
        }else{
            return methodInvocation.proceed();
        }
    }

    private CompensationInfo getCompensationInfo(Object target, Method method) {

        ConcurrentHashMap<Method, CompensationInfo> methodCache = this.targetCache.get(target);
        if (methodCache == null){
            methodCache = new ConcurrentHashMap<>();
        }
        CompensationInfo compensationInfoCache = methodCache.get(method);
        if (compensationInfoCache == null){

            CompensationInfo compensationInfo = NULL_COMPENSATION_INFO;
            Compensation  annotation = method.getAnnotation(Compensation.class);
            if (annotation != null){
                compensationInfo = CompensationAnnoUtil.parse(annotation);
            }
            methodCache.putIfAbsent(method,compensationInfo);
            compensationInfoCache = methodCache.get(method);

        }
        this.targetCache.putIfAbsent(target,methodCache);
        return compensationInfoCache == NULL_COMPENSATION_INFO ? null : compensationInfoCache;

    }



    @Override
    public boolean implementsInterface(Class<?> aClass) {
        return CompensationInterface.class.isAssignableFrom(aClass);
    }

}
