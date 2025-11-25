package cn.k.clazz.panda.sdk.annotation;

import cn.k.clazz.panda.sdk.enums.ConditionType;

import java.util.List;

public class WithResultListInfo {

    private List<WithResultInfo> withResultInfoList;

    private ConditionType type;

    public List<WithResultInfo> getWithResultInfoList() {
        return withResultInfoList;
    }

    public void setWithResultInfoList(List<WithResultInfo> withResultInfoList) {
        this.withResultInfoList = withResultInfoList;
    }

    public ConditionType getType() {
        return type;
    }

    public void setType(ConditionType type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "WithResultListInfo{" +
                "withResultInfoList=" + withResultInfoList +
                ", type=" + type +
                '}';
    }
}
