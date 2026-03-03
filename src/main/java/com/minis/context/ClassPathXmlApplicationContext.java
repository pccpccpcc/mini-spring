package com.minis.context;

import com.minis.beans.BeansException;
import com.minis.beans.factory.BeanFactory;
import com.minis.beans.factory.support.SimpleBeanFactory;
import com.minis.beans.factory.xml.XmlBeanDefinitionReader;
import com.minis.core.ClassPathXmlResource;

public class ClassPathXmlApplicationContext implements BeanFactory {
  SimpleBeanFactory simpleBeanFactory;

  public ClassPathXmlApplicationContext(String fileName) {
    ClassPathXmlResource resource = new ClassPathXmlResource(fileName);
    simpleBeanFactory = new SimpleBeanFactory();
    XmlBeanDefinitionReader xmlBeanDefinitionReader = new XmlBeanDefinitionReader(simpleBeanFactory);
    xmlBeanDefinitionReader.loadBeanDefinition(resource);

  }

  @Override
  public Object getBean(String beanName) throws BeansException {
    return simpleBeanFactory.getBean(beanName);
  }

  @Override
  public Boolean containsBean(String beanName) {
    return simpleBeanFactory.containsBean(beanName);
  }

  @Override
  public void registerBean(String beanName, Object obj) {
    simpleBeanFactory.registerBean(beanName, obj);
  }

}
