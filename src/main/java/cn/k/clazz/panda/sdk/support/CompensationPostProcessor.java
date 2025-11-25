package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.annotation.Compensation;
import cn.k.clazz.panda.sdk.api.CompensationCallBack;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.util.StringUtils;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static cn.k.clazz.panda.sdk.enums.Constant.APP_NAME;
import static cn.k.clazz.panda.sdk.enums.Constant.UNKNOWN_SYSTEM;


public class CompensationPostProcessor implements BeanPostProcessor {

    private Logger logger = LoggerFactory.getLogger(this.getClass());


    public Object postProcessBeforeInitialization(Object bean, String beanName) throws BeansException {
        return bean;
    }

    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {

        if (!(bean instanceof Compensation)){
            return bean;
        }
        Class<?> beanClass = bean.getClass();
        AnnotationMethodCheckInClassResolver resolver = new AnnotationMethodCheckInClassResolver(Compensation.class);
        ConcurrentHashMap<Method, Annotation> annotationMethods = resolver.getAnnotationMethods(beanClass);
        if (annotationMethods.size() == 0){
            return bean;
        }
        if (logger.isDebugEnabled()){
            logger.debug("{} comensation service is initialzing...",bean.getClass().getName());
        }
        Iterator<Map.Entry<Method, Annotation>> iterator = annotationMethods.entrySet().iterator();
        while (iterator.hasNext()){
            Map.Entry<Method, Annotation> entry = iterator.next();
            Method method = entry.getKey();
            Compensation compensation =  (Compensation)entry.getValue();
            String group = compensation.group();
            if (!StringUtils.hasLength(group)){
                String systemCode = compensation.systemCode();
                String compensationCode = compensation.code();
                if (!StringUtils.hasLength(systemCode)){
                    systemCode = EnvironmentHolder.getPropertyValue(APP_NAME,UNKNOWN_SYSTEM);
                }
                group = systemCode+"_"+compensationCode;
            }
            if (logger.isDebugEnabled()){
                logger.debug("CompensationCallBack dubbo service group name is {}",group);
            }
            Class<?>[] parameterTypes = method.getParameterTypes();
            CompensationCallBack proxyInstance = new CompensationJdkProxy(bean, method, parameterTypes,compensation).newInstance();
            DubboUtil.register(proxyInstance,group,CompensationCallBack.class);
        }

        return bean;
    }
}
