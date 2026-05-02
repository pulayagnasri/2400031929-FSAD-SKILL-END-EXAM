package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // 🔹 INSERT
        session.beginTransaction();

        CustomerAccount ca = new CustomerAccount(
                "Chinni",
                "Test Account",
                new Date(),
                "Active"
        );

        session.save(ca);

        session.getTransaction().commit();
        System.out.println("Record Inserted Successfully");

        // 🔹 UPDATE (by ID)
        session.beginTransaction();

        CustomerAccount updateObj = session.get(CustomerAccount.class, ca.getId());

        if(updateObj != null)
        {
            updateObj.setName("Updated Chinni");
            updateObj.setStatus("Inactive");

            session.update(updateObj);
            System.out.println("Record Updated Successfully");
        }

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}