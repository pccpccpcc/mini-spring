package com.minis.beans;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SimpleBeanFactory implements BeanFactory {
  private List<BeanDefinition> beanDefinitions = new ArrayList<>();
  private List<String> beanNames = new ArrayList<>();
  private Map<String, Object> singletons = new HashMap<>();

  @Override
  public Object getBean(String beanName) throws BeansException, ClassNotFoundException {
    Object singleton = singletons.get(beanName);
    if (singleton == null) {
      int i = beanNames.indexOf(beanName);
      if (i == -1) {
        throw new BeansException();
      }

      BeanDefinition beanDefinition = beanDefinitions.get(i);
      try {
        singleton = Class.forName(beanDefinition.getClassName()).newInstance();
        singletons.put(beanDefinition.getId(), singleton);
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
    return singleton;
  }

  @Override
  public void registerBeanDefinition(BeanDefinition beanDefinition) {
    beanDefinitions.add(beanDefinition);
    beanNames.add(beanDefinition.getId());
  }
}
