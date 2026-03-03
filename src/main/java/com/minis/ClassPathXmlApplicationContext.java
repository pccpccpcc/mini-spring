package com.minis;

import com.minis.beans.factory.config.BeanDefinition;
import org.dom4j.Document;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ClassPathXmlApplicationContext {

  private List<BeanDefinition> beanDefinitions = new ArrayList<>();
  private Map<String, Object> singletons = new HashMap<>();

  public ClassPathXmlApplicationContext(String filePath) {
    readXml(filePath);
    instanceBeans();
  }

  private void readXml(String filePath) {
    try {
      SAXReader saxReader = new SAXReader();
      InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(filePath);
      Document document = saxReader.read(inputStream);
      Element rootElement = document.getRootElement();
      for (Element element : (List<Element>) rootElement.elements()) {
        String id = element.attributeValue("id");
        String className = element.attributeValue("class");
        BeanDefinition beanDefinition = new BeanDefinition(id, className);
        beanDefinitions.add(beanDefinition);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private void instanceBeans() {
    for (BeanDefinition beanDefinition : beanDefinitions) {
      try {
        singletons.put(beanDefinition.getId(), Class.forName(beanDefinition.getClassName()).newInstance());
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }

  public Object getBean(String id) {
    return singletons.get(id);
  }
}
