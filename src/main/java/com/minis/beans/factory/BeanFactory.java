package com.minis.beans.factory;

import com.minis.beans.BeansException;
import com.minis.beans.factory.config.BeanDefinition;

public interface BeanFactory {
  Object getBean(String beanName) throws BeansException;

  Boolean containsBean(String beanName);

  void registerBean(String beanName, Object obj);
}
