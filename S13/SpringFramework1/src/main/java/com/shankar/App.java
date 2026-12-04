package com.shankar;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App
{
    public static void main( String[] args )
    {
        //creates container / also create object mention bean
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");


        Shop obj1 = context.getBean("shopBean1", Shop.class);
//        obj1.setAge(21);
        System.out.println(obj1.getAge());
        obj1.code();

/*
        Shop obj2 = (Shop)context.getBean("shopBean1");
        System.out.println(obj2.age);
//        obj2.code();
*/

        Computer com = context.getBean(Computer.class);

        Desktop obj =context.getBean(Desktop.class);

    }
}
