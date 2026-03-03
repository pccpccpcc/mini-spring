package com.minis.beans.factory.xml;

import com.minis.beans.factory.config.BeanDefinition;
import com.minis.beans.factory.support.SimpleBeanFactory;
import com.minis.core.Resource;
import org.dom4j.Element;

public class XmlBeanDefinitionReader implements BeanDefinitionReader {
  SimpleBeanFactory simpleBeanFactory;

  public XmlBeanDefinitionReader(SimpleBeanFactory simpleBeanFactory) {
    this.simpleBeanFactory = simpleBeanFactory;
  }

  public void loadBeanDefinition(Resource resource) {
    while (resource.hasNext()) {
      Element element = (Element) resource.next();
      String id = element.attributeValue("id");
      String className = element.attributeValue("class");
      BeanDefinition beanDefinition = new BeanDefinition(id, className);
      simpleBeanFactory.registerBeanDefinition(beanDefinition);
    }
  }
}
