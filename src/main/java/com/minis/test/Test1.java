package com.minis.test;

import com.minis.ClassPathXmlApplicationContext;
import com.minis.EntType;
import com.minis.beans.BeansException;
import org.apache.commons.beanutils.BeanUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class A {
  public Double score;

  public Double getScore() {
    return score;
  }

  public void setScore(Double score) {
    this.score = score;
  }
}

class B {
  public Double score;

  public Double getScore() {
    return score;
  }

  public void setScore(Double score) {
    this.score = score;
  }
}

public class Test1 {
  public static void main(String[] args) throws Exception {
    //test1();
    //test2();
    //test3();
    A a = new A();
    B b = new B();
    a.score = 1.23;
    BeanUtils.copyProperties(a, b);
    System.out.println(1);
  }

  private static void test1() {
    ClassPathXmlApplicationContext classPathXmlApplicationContext = new ClassPathXmlApplicationContext("beans.xml");
    AService aService = (AService) classPathXmlApplicationContext.getBean("aservice");
    aService.sayHello();
  }

  private static void test2() throws BeansException {
    com.minis.context.ClassPathXmlApplicationContext classPathXmlApplicationContext = new com.minis.context.ClassPathXmlApplicationContext("beans.xml");
    AService aService = (AService) classPathXmlApplicationContext.getBean("aservice");
    aService.sayHello();
  }

  private static void test3() {
    EntType entType2 = new EntType(100.02, 5, 1);
    EntType entType3 = new EntType(100.03, 6, 1);
    EntType entType4 = new EntType(100.04, 5, 1);
    EntType entType5 = new EntType(100.04, 5, 1);
    EntType entType1 = new EntType(100.01, 7, 0);
    List<EntType> entTypeList = new ArrayList<>();
    entTypeList.add(entType2);
    entTypeList.add(entType3);
    entTypeList.add(entType4);
    entTypeList.add(entType5);
    entTypeList.add(entType1);
    entTypeList.sort((o1, o2) -> {
      if (o1.legalRepNameScore > o2.legalRepNameScore) {
        return 1;
      } else if (o1.legalRepNameScore < o2.legalRepNameScore) {
        return -1;
      } else if (o1.entTypeScore > o2.entTypeScore) {
        return 1;
      } else if (o1.entTypeScore < o2.entTypeScore) {
        return -1;
      } else {
        return o1.score.compareTo(o2.score);
      }
    });
    System.out.println(1);
  }
}
