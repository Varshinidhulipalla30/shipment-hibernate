package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session s = sf.openSession();

        // INSERT
        Transaction t = s.beginTransaction();

        Shipment sh = new Shipment();
        sh.id = 1;
        sh.name = "Laptop";
        sh.status = "Shipped";

        s.save(sh);
        t.commit();

        System.out.println("Shipment Inserted Successfully");

        // DELETE
        s = sf.openSession();
        t = s.beginTransaction();

        Query<?> q = s.createQuery("delete from Shipment where id=:i");
        q.setParameter("i", 1);
        q.executeUpdate();

        t.commit();

        System.out.println("Shipment Deleted Successfully");

        s.close();
        sf.close();
    }
}