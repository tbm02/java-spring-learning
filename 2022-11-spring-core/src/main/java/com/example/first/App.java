package com.example.first;

import java.io.IOException;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws IOException
    {
        // System.out.println( "Hello World!" );
        ApplicationContext ap = new ClassPathXmlApplicationContext("spring-context.xml");
        Vehicle v = (Vehicle) ap.getBean("vehicle");
        Student s = (Student) ap.getBean("kl");
        // s.obj.run();
        s.getObj().run();
        System.out.println(s);
        
        v.run();
        
    }
}
