package org.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) {
        Employee emp = new Employee();
        emp.setId(1);
        emp.setName("Hema");
        emp.setAge(23);

        Configuration con = new Configuration();
        con.addAnnotatedClass(Employee.class);
//        .class because it works at run time
        con.configure();
        System.out.println("Configured");

        SessionFactory sf = con.buildSessionFactory();
        Session session =sf.openSession();
        session.persist(emp);
        Transaction transaction = session.beginTransaction();
        transaction.commit();


        Employee emp1 = session.get(Employee.class,1);
        System.out.println(emp1);

    }
}


