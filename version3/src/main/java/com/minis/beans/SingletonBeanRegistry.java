package com.minis.beans;

public interface SingletonBeanRegistry {
  void registerSingleton(String beanName, Object singletonObject);

  void removeSingleton(String beanName);
  
  Object getSingleton(String beanName);

  boolean containsSingleton(String beanName);

}
