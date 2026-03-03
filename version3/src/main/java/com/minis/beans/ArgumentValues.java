package com.minis.beans;

import java.util.ArrayList;
import java.util.List;

public class ArgumentValues {
    private List<ArgumentValue> argumentValueList = new ArrayList<>();
    
    public List<ArgumentValue> getArgumentValueList() {
        return argumentValueList;
    }
    
    public void setArgumentValueList(List<ArgumentValue> argumentValueList) {
        this.argumentValueList = argumentValueList;
    }
    
    public void addArgumentValue(ArgumentValue argumentValue) {
        argumentValueList.add(argumentValue);
    }

    public boolean isEmpty() {
        return argumentValueList.isEmpty();
    }
    
    public int getArgumentCount() {
        return argumentValueList.size();
    }
}
