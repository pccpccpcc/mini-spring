package com.minis.beans;

import com.minis.core.Resource;
import org.dom4j.Element;

import java.util.ArrayList;
import java.util.List;


public class XmlBeanDefinitionReader {
  SimpleBeanFactory simpleBeanFactory;

  public XmlBeanDefinitionReader(SimpleBeanFactory simpleBeanFactory) {
    this.simpleBeanFactory = simpleBeanFactory;
  }

  public void loadBeanDefinitions(Resource resource) {
    while (resource.hasNext()) {
      Element element = (Element) resource.next();
      String beanId = element.attributeValue("id");
      String beanClassName = element.attributeValue("class");
      BeanDefinition beanDefinition = new BeanDefinition(beanId, beanClassName);
      
      ArgumentValues argumentValues = new ArgumentValues();
      List<Element> constuctorElementList = element.elements("constructor-arg");
      for (Element constructorElement : constuctorElementList) {
        String cType = constructorElement.attributeValue("type");
        String cName = constructorElement.attributeValue("name");
        String cValue = constructorElement.attributeValue("value");
        argumentValues.addArgumentValue(new ArgumentValue(cType, cName, cValue));
      }
      beanDefinition.setArgumentValues(argumentValues);
  
      PropertyValues propertyValues = new PropertyValues();
      List<Element> propertyElementList = element.elements("property");
      for (Element propertyElement : propertyElementList) {
        String pType = propertyElement.attributeValue("type");
        String pName = propertyElement.attributeValue("name");
        String pValue = propertyElement.attributeValue("value");
        propertyValues.addPropertyValue(new PropertyValue(pType, pName, pValue));
      }
      beanDefinition.setPropertyValues(propertyValues);
      
      simpleBeanFactory.registerBeanDefinition(beanId, beanDefinition);
    }
  }
}
