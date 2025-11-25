package cn.k.clazz.panda.sdk.enums;

public enum ConditionType {

    OR("or","或者"),
    AND("and","或者"),
    ;

    private String name;

    private String desc;

    ConditionType(String name,String desc){

        this.name = name;
        this.desc = desc;
    }

    public String getName() {
        return name;
    }

    public String getDesc() {
        return desc;
    }
}
