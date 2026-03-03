package com.minis.core;

import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;

import java.io.InputStream;
import java.util.Iterator;

public class ClassPathXmlResource implements Resource {
  Iterator<Element> elementIterator;

  public ClassPathXmlResource(String fileName) {
    SAXReader saxReader = new SAXReader();
    InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream(fileName);
    try {
      elementIterator = saxReader.read(inputStream).getRootElement().elementIterator();
    } catch (DocumentException e) {
      e.printStackTrace();
    }
  }

  @Override
  public boolean hasNext() {
    return elementIterator.hasNext();
  }

  @Override
  public Object next() {
    return elementIterator.next();
  }

  @Override
  public void remove() {

  }

}
