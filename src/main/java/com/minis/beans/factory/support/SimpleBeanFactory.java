package com.minis.beans.factory.support;

import com.minis.beans.BeansException;
import com.minis.beans.factory.BeanFactory;
import com.minis.beans.factory.config.BeanDefinition;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class SimpleBeanFactory extends DefaultSingletonBeanRegistry implements BeanFactory {
  private Map<String, BeanDefinition> beanDefinitions = new ConcurrentHashMap<>();

  public SimpleBeanFactory() {}

  @Override
  public Object getBean(String beanName) throws BeansException {
    Object singleton = getSingleton(beanName);
    if (singleton == null) {
      BeanDefinition beanDefinition = beanDefinitions.get(beanName);
      if (beanDefinition == null) {
        throw new BeansException("invalid beanName");
      }
      try {
        singleton = Class.forName(beanDefinition.getClassName()).newInstance();
      } catch (ClassNotFoundException | InstantiationException | IllegalAccessException e) {
        throw new BeansException("class not found, className:" + beanDefinition.getClassName());
      }
      registerSingleton(beanName, singleton);
    }
    return singleton;
  }

  @Override
  public Boolean containsBean(String beanName) {
    return containsSingleton(beanName);
  }

  @Override
  public void registerBean(String beanName, Object obj) {
    registerSingleton(beanName, obj);
  }

  public void registerBeanDefinition(BeanDefinition beanDefinition) {
    beanDefinitions.put(beanDefinition.getId(), beanDefinition);
  }
}
