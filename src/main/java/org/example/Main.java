package org.example;

import Model.StudentModel;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

    public static void main(String[] args) {

        SessionFactory sf =
                new Configuration()
                        .configure()
                        .buildSessionFactory();

        Session session = sf.openSession();

        // CREATE
        Transaction tx1 = session.beginTransaction();

        StudentModel student =
                new StudentModel(
                        "Micky",
                        22,
                        101
                );

        session.persist(student);

        tx1.commit();

        System.out.println("Student Created");

        // READ
        StudentModel fetched =
                session.get(StudentModel.class, 1);

        System.out.println(fetched);

        // UPDATE
        Transaction tx2 = session.beginTransaction();

        fetched.setName("Mickey");

        tx2.commit();

        System.out.println("Student Updated");

        // DELETE
        Transaction tx3 = session.beginTransaction();

        session.remove(fetched);

        tx3.commit();

        System.out.println("Student Deleted");

        session.close();
        sf.close();
    }
}