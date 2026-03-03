package com.minis;

public class Test1 {
  public static void main(String[] args) {
    ClassPathXmlApplicatonContext classPathXmlApplicatonContext = new ClassPathXmlApplicatonContext("beans.xml");
    AService aService = (AService)classPathXmlApplicatonContext.getBean("aservice");
    aService.sayHello();
  }
}
