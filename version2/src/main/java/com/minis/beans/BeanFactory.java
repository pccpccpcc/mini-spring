package com.minis.beans;

public interface BeanFactory {
  Object getBean(String name) throws BeansException, ClassNotFoundException;

  void registerBeanDefinition(BeanDefinition beanDefinition);
}
