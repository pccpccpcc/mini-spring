package com.minis.beans;

public class BeanDefinition {
    private static final String SCOPE_SINGLETON = "singleton";
    private static final String SCOPE_PROTOTYPE = "prototype";
    
    private String id;
    private String className;
    
    private ArgumentValues argumentValues;
    private PropertyValues propertyValues;
    
    private String scope = SCOPE_SINGLETON;
    
    private boolean lazyInit = false;
    
    
    public BeanDefinition(String id, String className) {
        this.id = id;
        this.className = className;
    }
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getClassName() {
        return className;
    }
    
    public void setClassName(String className) {
        this.className = className;
    }
    
    public static String getScopeSingleton() {
        return SCOPE_SINGLETON;
    }
    
    public static String getScopePrototype() {
        return SCOPE_PROTOTYPE;
    }
    
    public ArgumentValues getArgumentValues() {
        return argumentValues;
    }
    
    public void setArgumentValues(ArgumentValues argumentValues) {
        this.argumentValues = argumentValues;
    }
    
    public PropertyValues getPropertyValues() {
        return propertyValues;
    }
    
    public void setPropertyValues(PropertyValues propertyValues) {
        this.propertyValues = propertyValues;
    }
    
    public String getScope() {
        return scope;
    }
    
    public void setScope(String scope) {
        this.scope = scope;
    }
    
    public boolean isLazyInit() {
        return lazyInit;
    }
    
    public void setLazyInit(boolean lazyInit) {
        this.lazyInit = lazyInit;
    }
}
