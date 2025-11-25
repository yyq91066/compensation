package cn.k.clazz.panda.sdk.annotation;

import cn.k.clazz.panda.sdk.enums.ConditionType;

import java.lang.annotation.*;

@Target({ElementType.TYPE,ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface WithResultList {

    WithResult[] value() default {};

    ConditionType type() default ConditionType.OR;
}
