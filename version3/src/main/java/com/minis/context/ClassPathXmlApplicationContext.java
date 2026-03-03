package com.minis.context;

import com.minis.beans.BeanFactory;
import com.minis.beans.BeansException;
import com.minis.beans.SimpleBeanFactory;
import com.minis.beans.XmlBeanDefinitionReader;
import com.minis.core.ClassPathXmlResource;
import com.minis.core.Resource;

public class ClassPathXmlApplicationContext implements BeanFactory {
  BeanFactory beanFactory;

  public ClassPathXmlApplicationContext(String fileName) {
    Resource resource = new ClassPathXmlResource(fileName);
    SimpleBeanFactory simpleBeanFactory = new SimpleBeanFactory();
    XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(simpleBeanFactory);
    xmlBeanDefinitionReader.loadBeanDefinitions(resource);
    this.beanFactory = simpleBeanFactory;
  }

  @Override
  public Object getBean(String name) throws BeansException {
    return this.beanFactory.getBean(name);
  }

  @Override
  public Boolean containsBean(String name) {
    return this.beanFactory.containsBean(name);
  }

  @Override
  public void registerBean(String beanName, Object obj) {
    this.beanFactory.registerBean(beanName, obj);
  }
}
