package com.minis;

import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * ClassPathXmlApplicatonContext - XML application context loader.
 *
 * Loads bean definitions from XML configuration files located in the classpath
 * and instantiates singleton beans. This class serves as the core container
 * for the mini Spring framework, managing bean lifecycle and providing
 * bean retrieval functionality.
 *
 * @author
 * @since 1.0
 */
public class ClassPathXmlApplicatonContext {

  private List<BeanDefinition> beanDefinitions = new ArrayList<>();
  private Map<String, Object> singletons = new HashMap<>();

  /**
   * Constructs a ClassPathXmlApplicatonContext by loading bean definitions
   * from the specified XML configuration file and instantiating singleton beans.
   *
   * @param fileName the name of the XML configuration file located in the classpath
   */
  public ClassPathXmlApplicatonContext(String fileName) {
    this.readXml(fileName);
    this.instanceBeans();
  }

  /**
   * Reads and parses the XML configuration file to extract bean definitions.
   *
   * Parses the XML file using dom4j, iterates through bean elements in the root,
   * and creates BeanDefinition objects containing bean id and class name.
   *
   * @param fileName the name of the XML configuration file to read
   */
  private void readXml(String fileName) {
    SAXReader saxReader = new SAXReader();
    try {
      URL url = this.getClass().getClassLoader().getResource(fileName);
      Document document = saxReader.read(url);
      Element rootElement = document.getRootElement();
      for (Element element : (List<Element>) rootElement.elements()) {
        String beanId = element.attributeValue("id");
        String beanClassName = element.attributeValue("class");
        BeanDefinition beanDefinition = new BeanDefinition(beanId, beanClassName);
        beanDefinitions.add(beanDefinition);
      }
    } catch (DocumentException e) {
      e.printStackTrace();
    }
  }

  /**
   * Instantiates all singleton beans defined in the configuration.
   *
   * Iterates through all bean definitions, loads each bean class using reflection,
   * creates a new instance, and stores it in the singleton cache map.
   */
  private void instanceBeans() {
    for (BeanDefinition beanDefinition : beanDefinitions) {
      try {
        singletons.put(beanDefinition.getId(), Class.forName(beanDefinition.getClassName()).newInstance());
      } catch (Exception e) {
        e.printStackTrace();
      }
    }
  }

  /**
   * Retrieves a singleton bean instance by name.
   *
   * @param beanName the name/id of the bean to retrieve
   * @return the bean instance, or null if no bean with the specified name exists
   */
  public Object getBean(String beanName) {
    return singletons.get(beanName);
  }
}
