package cn.k.clazz.panda.sdk.annotation;

import cn.k.clazz.panda.sdk.enums.GapPolicy;

import java.io.Serializable;
import java.util.concurrent.TimeUnit;

public class CompensationInfo implements Serializable {

    private static final long serialVersionUID = -8440138414960315183L;

    private String code;

    private String name;

    private String systemCode;

    private String group;

    private WithExceptionInfo withExceptionInfo;

    private WithResultInfo withResultInfo;

    private WithResultListInfo withResultListInfo;

    private Integer limit;

    private Integer logKeepDays;

    private String errorTag;

    private String errorMessage;

    private Integer gapTime;

    private TimeUnit gapTimeUnit;

    private GapPolicy gapPolicy;

    private Boolean open;

    public Integer getGapTime() {
        return gapTime;
    }

    public void setGapTime(Integer gapTime) {
        this.gapTime = gapTime;
    }

    public TimeUnit getGapTimeUnit() {
        return gapTimeUnit;
    }

    public void setGapTimeUnit(TimeUnit gapTimeUnit) {
        this.gapTimeUnit = gapTimeUnit;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getSystemCode() {
        return systemCode;
    }

    public void setSystemCode(String systemCode) {
        this.systemCode = systemCode;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public WithExceptionInfo getWithExceptionInfo() {
        return withExceptionInfo;
    }

    public void setWithExceptionInfo(WithExceptionInfo withExceptionInfo) {
        this.withExceptionInfo = withExceptionInfo;
    }

    public WithResultInfo getWithResultInfo() {
        return withResultInfo;
    }

    public void setWithResultInfo(WithResultInfo withResultInfo) {
        this.withResultInfo = withResultInfo;
    }

    public Integer getLimit() {
        return limit;
    }

    public void setLimit(Integer limit) {
        this.limit = limit;
    }

    public Integer getLogKeepDays() {
        return logKeepDays;
    }

    public void setLogKeepDays(Integer logKeepDays) {
        this.logKeepDays = logKeepDays;
    }

    public String getErrorTag() {
        return errorTag;
    }

    public void setErrorTag(String errorTag) {
        this.errorTag = errorTag;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
    }

    public Boolean getOpen() {
        return open;
    }

    public void setOpen(Boolean open) {
        this.open = open;
    }

    public WithResultListInfo getWithResultListInfo() {
        return withResultListInfo;
    }

    public void setWithResultListInfo(WithResultListInfo withResultListInfo) {
        this.withResultListInfo = withResultListInfo;
    }

    public GapPolicy getGapPolicy() {
        return gapPolicy;
    }

    public void setGapPolicy(GapPolicy gapPolicy) {
        this.gapPolicy = gapPolicy;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "CompensationInfo{" +
                "code='" + code + '\'' +
                ", name='" + name + '\'' +
                ", systemCode='" + systemCode + '\'' +
                ", group='" + group + '\'' +
                ", withExceptionInfo=" + withExceptionInfo +
                ", withResultInfo=" + withResultInfo +
                ", withResultListInfo=" + withResultListInfo +
                ", limit=" + limit +
                ", logKeepDays=" + logKeepDays +
                ", errorTag='" + errorTag + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", gapMinuter=" + gapTime +
                ", gapPolicy=" + gapPolicy +
                ", open=" + open +
                '}';
    }
}
