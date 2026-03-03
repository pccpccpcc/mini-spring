package com.minis.beans.factory.xml;

import com.minis.core.Resource;

public interface BeanDefinitionReader {
  void loadBeanDefinition(Resource resource);
}
