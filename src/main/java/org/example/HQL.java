package org.example;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class HQL {
    static void main(String[] args){
        SessionFactory sf = new Configuration().addAnnotatedClass(laptops.class).configure().buildSessionFactory();
        Session session = sf.openSession();
        Query query = session.createQuery("from laptops", laptops.class);

        List<laptops> list = query.getResultList();
        for(laptops lap:list){
            System.out.println(lap);
        }
        Query query2 = session.createQuery("from laptops where price > 45000", laptops.class);

        List<laptops> list2 = query2.getResultList();
        System.out.println("Laptop details above 45k");
        for(laptops lap:list2){
            System.out.println(lap);
        }

        Query query3 = session.createQuery("select price from laptops");

        List<Integer> list3 = query3.getResultList();
        for(Integer lap:list3){
            System.out.println(lap);
        }

    }
}
