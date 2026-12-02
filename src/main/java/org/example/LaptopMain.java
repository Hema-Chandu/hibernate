package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LaptopMain {
    static void main(String[]args){
        laptops laptop = new laptops();
        laptop.setId(3);
        laptop.setPrice(70000);
        laptop.setRam(12);

        SessionFactory sf = new Configuration().addAnnotatedClass(laptops.class).configure().buildSessionFactory();
        Session session = sf.openSession();
        session.persist(laptop);
        Transaction transaction = session.beginTransaction();
        transaction.commit();

//        laptops laptop1 = new laptops();
//        laptop1.setId(2);
//        laptop1.setPrice(40000);
//        laptop1.setRam(12);
//        session.merge(laptop1);
  //      transaction.commit();

//        laptops laptop3 = session.get(laptops.class,2);
//        System.out.println(laptop3);

//        session.close();
//        sf.close();
    }
}
