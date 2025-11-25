package cn.k.clazz.panda.sdk.annotation;


import cn.k.clazz.panda.sdk.enums.GapPolicy;

import java.lang.annotation.*;
import java.util.concurrent.TimeUnit;

@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Compensation {

    /**
     * 唯一补偿码
     */
    String code();


    /**
     * 系统码,默认将读取dubbo.application.name属性值
     */
    String systemCode() default "";

    /**
     * 补偿名
     * @return
     */
    String name() default "";

    /**
     * dubbo服务分组名，默认系统码+“_”+补偿码
     */
    String group() default "";

    /**
     * 根据异常补偿
     * @return
     */
    WithException withException() default @WithException;

    /**
     * 根据结果补偿
     * @return
     */
    WithResult withResult() default @WithResult;

    /**
     * 根据多个结果补偿
     * @return
     */
    WithResultList withResultList() default @WithResultList;


    /**
     * 补偿间隔时间 表示每次补偿任务之间的最小间隔时间
     * @return
     */
    int gapTime() default 30;

    /**
     * 补偿间隔时间单位
     * @return
     */
    TimeUnit gapTimeUnit() default TimeUnit.SECONDS;

    /**
     * 补偿间隔策略，默认等增策略
     * @return
     */
    GapPolicy gapPolicy() default GapPolicy.EQUAL_INCREASE_GAP_TIME;

    /**
     * 补偿次数上限,默认4次
     * @return
     */
    int limit() default 4;

    /**
     * 日志保留天数，默认7天
     * @return
     */
    int logKeepDays() default 7;

    /**
     * 错误标签
     */
    String errorTag() default "";

    /**
     * 错误信息
     */
    String errorMessage() default "";

    /**
     * 配置开关，默认开启
     * @return
     */
    boolean open() default true;


}
