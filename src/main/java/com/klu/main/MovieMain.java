package com.klu.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import com.klu.entity.Movie;

import java.util.Date;

public class MovieMain
{
    public static void main(String[] args)
    {
        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .buildSessionFactory();

        Session session = factory.openSession();

        // I. INSERT RECORD
        Transaction tx1 = session.beginTransaction();

        Movie m1 = new Movie("Inception", new Date(), "Released", "Sci-Fi", 8.8);
        session.save(m1);

        System.out.println("Movie Inserted Successfully");

        tx1.commit();

        // II. UPDATE USING HQL (Positional Parameters)
        Transaction tx2 = session.beginTransaction();

        String hql = "update Movie set name=?1, status=?2 where id=?3";

        Query query = session.createQuery(hql);
        query.setParameter(1, "Interstellar");
        query.setParameter(2, "Updated");
        query.setParameter(3, m1.getId());

        int result = query.executeUpdate();

        System.out.println("Rows Updated: " + result);

        tx2.commit();

        session.close();
        factory.close();
    }
}