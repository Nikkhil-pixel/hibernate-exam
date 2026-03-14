package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration().configure().buildSessionFactory();

        // INSERT OPERATION
        Session session = factory.openSession();
        session.beginTransaction();

        CustomerAccount c = new CustomerAccount("Nikkhil", "Premium Customer", new Date(), "Active");

        session.save(c);

        session.getTransaction().commit();
        System.out.println("Record Inserted");

        session.close();


        // UPDATE OPERATION
        Session session2 = factory.openSession();
        session2.beginTransaction();

        CustomerAccount acc = session2.get(CustomerAccount.class, 1);

        if(acc != null) {
            acc.setStatus("Inactive");
            session2.update(acc);
            System.out.println("Record Updated");
        } else {
            System.out.println("Record not found");
        }

        session2.getTransaction().commit();
        session2.close();

        factory.close();
    }
}