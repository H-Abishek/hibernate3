package com.hribernate.hibernate3;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	Configuration confg = new Configuration();
    	confg.configure("hibernate.cfg.xml");
    	
    	SessionFactory sessionfactory =  confg.buildSessionFactory();
    	Session session =  sessionfactory.openSession();
    	Transaction trans =  session.beginTransaction();
    	Employee res =  session.get(Employee.class,1);
    	System.out.println(res);
    	trans.commit();
    	session.close();
    	sessionfactory.close();
    }
}
