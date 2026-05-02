package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Booking.class)
                .buildSessionFactory();

        Session s = sf.openSession();

        // INSERT
        s.beginTransaction();
        s.persist(new Booking("Rahul","2026-05-01","Confirmed"));
        s.persist(new Booking("Anita","2026-05-02","Pending"));
        s.getTransaction().commit();

        // FETCH
        s.beginTransaction();
        List<Booking> list = s.createQuery("from Booking", Booking.class).list();

        for(Booking b : list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getStatus());
        }

        s.getTransaction().commit();

        s.close();
        sf.close();
    }
}