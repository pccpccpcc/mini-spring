package com.minis.context;

import com.minis.beans.*;
import com.minis.core.ClassPathXmlResource;
import com.minis.core.Resource;

public class ClassPathXmlApplicationContext implements BeanFactory {
  BeanFactory beanFactory;

  public ClassPathXmlApplicationContext(String fileName) {
    Resource resource = new ClassPathXmlResource(fileName);
    BeanFactory beanFactory = new SimpleBeanFactory();
    XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(beanFactory);
    xmlBeanDefinitionReader.loadBeanDefinitions(resource);
    this.beanFactory = beanFactory;
  }

  @Override
  public Object getBean(String name) throws BeansException, ClassNotFoundException {
    return beanFactory.getBean(name);
  }

  @Override
  public void registerBeanDefinition(BeanDefinition beanDefinition) {
    beanFactory.registerBeanDefinition(beanDefinition);
  }
}
