package cn.k.clazz.panda.sdk.support;

import cn.k.clazz.panda.sdk.annotation.WithResultInfo;
import cn.k.clazz.panda.sdk.api.Policy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.StringUtils;

import java.lang.reflect.Field;
import java.util.Set;

public class BasedResultPolicy implements Policy {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private static final String REGEX = "\\.";

    private WithResultInfo resultInfo;

    private Object target;

    public BasedResultPolicy(WithResultInfo resultInfo, Object target) {
        this.resultInfo = resultInfo;
        this.target = target;
    }

    @Override
    public Boolean match() {

        if (!resultInfo.getOpen()){
            return false;
        }

        String key = resultInfo.getKey();
        Set<String> valueSet = resultInfo.getValueSet();

        if (!StringUtils.hasLength(key)){
            return false;
        }
        String[] fieldNames = key.split(REGEX);
        Object parseValue = target;
        for (int i = 1; i < fieldNames.length; i++){
            parseValue = getFieldValue(parseValue, fieldNames[i]);
            if (parseValue == null)break;
        }
        return valueSet.contains(parseValue != null ? parseValue.toString():parseValue);

    }

    private Object getFieldValue(Object targetOrigin,String fieldName){

        Object targetObj = null;
        Field nodeField = null;
        for (Class<?> clazz = targetOrigin.getClass(); !clazz.equals(Object.class) && targetObj == null; clazz = clazz.getSuperclass()){
            boolean accessibleTag = false;
            try {
                nodeField = clazz.getDeclaredField(fieldName);
                if (!nodeField.isAccessible()){
                    accessibleTag = true;
                    nodeField.setAccessible(true);
                }
                targetObj = nodeField.get(targetOrigin);
            } catch (NoSuchFieldException e) {
                continue;
            } catch (IllegalAccessException e) {
                logger.error("[补偿服务]-解析字段失败！",e);
            }finally {
                if (accessibleTag && nodeField != null){
                    nodeField.setAccessible(false);
                }
            }
        }
        return targetObj;
    }



}
