package com.test;
 
import javax.xml.crypto.dsig.spec.C14NMethodParameterSpec;
 
import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;
 
import jakarta.persistence.Entity;

import jakarta.persistence.GeneratedValue;

import jakarta.persistence.GenerationType;

import jakarta.persistence.Id;

import jakarta.persistence.Table;
 
@Entity

@Table(name = "customer1")

public class Customer {

	@Id

    @GeneratedValue(strategy = GenerationType.AUTO)

    private int id;

    private String name;

    private String email;

    public int getId() { return id; }

    public void setId(int id) { this.id = id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public static void main(String[] args) {

        Configuration cfg = new Configuration();

        cfg.configure("hibernate.cfg.xml");

        cfg.addAnnotatedClass(Customer.class);

        SessionFactory sf = cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction t1 = session.beginTransaction();

        Customer obj = new Customer();

        //create

        Customer c = new Customer();

        c.setName("Ravi");

        c.setEmail("ravi@gmail.com");

        session.persist(c);

        session.flush();

        t1.commit();

        System.out.println("Customer Inserted");

        //Read

        Transaction tRead = session.beginTransaction();

        Customer readCust = session.get(Customer.class, c.getId());

        if (readCust != null) {

            System.out.println("READ DATA:");

            System.out.println("ID    : " + readCust.getId());

            System.out.println("NAME  : " + readCust.getName());

            System.out.println("EMAIL : " + readCust.getEmail());

        } else {

            System.out.println("Customer Not Found");

        }

        tRead.commit();

      //update 

        Transaction t2 = session.beginTransaction();

        Customer c1=session.get(Customer.class,1);

        c1.setEmail("Ravi123@gmail.com");

        t2.commit();

        //delete

        Transaction t3 = session.beginTransaction();

        Customer c2=session.get(Customer.class,c.getId());

        if(c2!=null) {

        	session.remove(c2);;

        	System.out.println("Deleted");

        }

        else {

        	System.out.println("Customer not found");

        }

        t3.commit();

        session.close();

        sf.close();

    }
 
}

 