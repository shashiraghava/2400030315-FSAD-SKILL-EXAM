package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // INSERT OPERATION
        session.beginTransaction();

        Product p = new Product();
        p.setName("Laptop");
        p.setDescription("Dell Laptop");
        p.setStatus("Available");
        p.setDate(new Date());

        session.save(p);

        session.getTransaction().commit();

        System.out.println("Product Inserted Successfully");



        // UPDATE OPERATION
        session.beginTransaction();

        Product p1 = session.get(Product.class, 1);  // ID = 1

        if(p1 != null)
        {
            p1.setStatus("Sold");
            session.update(p1);
        }

        session.getTransaction().commit();

        System.out.println("Product Updated Successfully");


        session.close();
        sf.close();
    }
}
