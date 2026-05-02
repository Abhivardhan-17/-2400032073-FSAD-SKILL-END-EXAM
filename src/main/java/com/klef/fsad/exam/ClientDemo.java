package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Delivery.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery();
        d.setId(101);
        d.setName("Order1");
        d.setDate(new Date());
        d.setStatus("Delivered");

        session.save(d);

        String hql = "delete from Delivery where id=?1";
        Query query = session.createQuery(hql);
        query.setParameter(1, 101);

        int result = query.executeUpdate();
        System.out.println("Rows Deleted: " + result);

        tx.commit();
        session.close();
        sf.close();
    }
}