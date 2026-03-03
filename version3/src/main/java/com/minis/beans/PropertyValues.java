package com.minis.beans;

import java.util.ArrayList;
import java.util.List;

public class PropertyValues {
    private List<PropertyValue> propertyValueList = new ArrayList<>();
    
    public List<PropertyValue> getPropertyValueList() {
        return this.propertyValueList;
    }
    
    public void setPropertyValueList(List<PropertyValue> propertyValueList) {
        this.propertyValueList = propertyValueList;
    }
    
    public void addPropertyValue(PropertyValue propertyValue) {
        this.propertyValueList.add(propertyValue);
    }
    
    public boolean isEmpty() {
        return propertyValueList.isEmpty();
    }
    
    public int size() {
        return propertyValueList.size();
    }
    
}
