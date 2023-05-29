package com.borets.wedb.queryconditions;

import io.jmix.core.querycondition.JpqlCondition;

public class QueryCondition {
    JpqlCondition condition;
    String paramName;
    Object paramValue;

    public QueryCondition(JpqlCondition condition, String paramName, Object paramValue) {
        this.condition = condition;
        this.paramName = paramName;
        this.paramValue = paramValue;
    }

    public JpqlCondition getCondition() {
        return this.condition;
    }

    public String getParamName() {
        return this.paramName;
    }

    public Object getParamValue() {
        return this.paramValue;
    }


}
