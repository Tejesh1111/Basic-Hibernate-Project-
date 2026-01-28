package com.tejesh.hibernate_setup;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //System.out.println( "Hello World!" );
    	try {
    		SessionFactory factory=new Configuration().configure().buildSessionFactory();
    		System.out.println("Hibernate Setup sucessful");
    		factory.close();
    	}catch(Exception e) {
    		e.printStackTrace();
    	}
    }
}
