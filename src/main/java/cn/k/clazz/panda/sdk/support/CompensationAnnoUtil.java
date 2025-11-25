package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.annotation.*;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static cn.k.clazz.panda.sdk.enums.Constant.APP_NAME;
import static cn.k.clazz.panda.sdk.enums.Constant.UNKNOWN_SYSTEM;


public class CompensationAnnoUtil {

    private final static String ERROR_TAG_1 = "基于异常补偿";

    private final static String ERROR_TAG_2 = "基于结果补偿";

    private final static String ERROR_TAG_3 = "基于异常或结果补偿";




    public static CompensationInfo parse(Compensation compensation){

        if (compensation == null){
            return null;
        }
        CompensationInfo compensationInfo = new CompensationInfo();
        String code = compensation.code();
        String systemCode = compensation.systemCode();
        if (!StringUtils.hasLength(systemCode)){
            systemCode = EnvironmentHolder.getPropertyValue(APP_NAME, UNKNOWN_SYSTEM);
        }
        String group = compensation.group();
        if (!StringUtils.hasLength(group)){
            group = systemCode+"_"+code;
        }
        compensationInfo.setCode(code);
        compensationInfo.setName(compensation.name());
        compensationInfo.setSystemCode(systemCode);
        compensationInfo.setGroup(group);
        compensationInfo.setOpen(compensation.open());
        compensationInfo.setLimit(compensation.limit());
        compensationInfo.setLogKeepDays(compensation.logKeepDays());
        compensationInfo.setGapTime(compensation.gapTime());
        compensationInfo.setGapTimeUnit(compensation.gapTimeUnit());
        compensationInfo.setGapPolicy(compensation.gapPolicy());
        compensationInfo.setWithResultInfo(parse(compensation.withResult()));
        compensationInfo.setWithExceptionInfo(parse(compensation.withException()));
        compensationInfo.setWithResultListInfo(parse(compensation.withResultList()));

        String errorTag = "";
        if (StringUtils.isEmpty(compensation.errorTag())){
            if (compensationInfo.getWithExceptionInfo().getOpen()){
                errorTag = ERROR_TAG_1;
            }
            if (compensationInfo.getWithResultInfo().getOpen() || compensationInfo.getWithResultListInfo().getWithResultInfoList().size() > 0){
                errorTag = ERROR_TAG_2;
            }
            if (compensationInfo.getWithExceptionInfo().getOpen() && compensationInfo.getWithResultInfo().getOpen()){
                errorTag = ERROR_TAG_3;
            }
        }else{
            errorTag = compensation.errorTag();
        }

        compensationInfo.setErrorTag(errorTag);
        compensationInfo.setErrorMessage(compensation.errorMessage());

        return compensationInfo;

    }

    public static WithExceptionInfo parse(WithException withException){

        WithExceptionInfo withExceptionInfo = new WithExceptionInfo();
        withExceptionInfo.setOpen(withException.open());
        withExceptionInfo.setValue(withException.value());
        withExceptionInfo.setIncludes(withException.includes());
        withExceptionInfo.setExcludes(withException.excludes());
        withExceptionInfo.setThrowExceptionTag(withException.throwExceptionTag());
        return withExceptionInfo;
    }

    public static WithResultInfo parse(WithResult withResult){

        WithResultInfo withResultInfo = new WithResultInfo();
        withResultInfo.setOpen(withResult.open());
        withResultInfo.setKey(withResult.key());
        withResultInfo.setValueSet(Arrays.stream(withResult.value()).collect(Collectors.toSet()));
        return withResultInfo;
    }

    public static WithResultListInfo parse(WithResultList withResultList){

        WithResultListInfo withResultListInfo = new WithResultListInfo();
        List<WithResultInfo> withResultInfoList = new ArrayList<>();
        WithResult[] withResults = withResultList.value();
        if (withResults != null && withResults.length > 0){
            for (WithResult withResult : withResults){
                withResultInfoList.add(parse(withResult));
            }
        }

        withResultListInfo.setWithResultInfoList(withResultInfoList);
        withResultListInfo.setType(withResultList.type());
        return withResultListInfo;
    }
}
