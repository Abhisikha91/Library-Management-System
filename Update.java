package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Update {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .addAnnotatedClass(Book.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        session.beginTransaction();

        User user = session.get(User.class, 1);
        user.setName("Abhisikha Panda");

        Book book = session.get(Book.class, 1);
        book.setbAuthor("Shaurya Kapoor");
        book.setbName("The Art Of Not Overthinking");

        session.getTransaction().commit();

        session.close();
        factory.close();

        System.out.println("Data Updated Successfully");
    }
}