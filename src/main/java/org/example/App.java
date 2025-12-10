package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");

      Alien obj1=(Alien)context.getBean("alien");
     //  obj1.age=16;
      // System.out.println(obj1.age);
       // Alien obj2=(Alien)context.getBean("alien");
        //System.out.println(obj2.age);

        obj1.run();



    }
}
