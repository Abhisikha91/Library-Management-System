package com.example;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Read {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(User.class)
                .addAnnotatedClass(Book.class)
                .addAnnotatedClass(Issue.class)
                .buildSessionFactory();

        Session session = factory.openSession();

        session.beginTransaction();

        User user = session.get(User.class, 1);

        System.out.println("User ID: " + user.getId());
        System.out.println("Name: " + user.getName());
        System.out.println("Roll No: " + user.getRollNo());

        Book book= session.get(Book.class, 1 );
        System.out.println("Book Id:" + book.getBid());
        System.out.println("Book Name:" + book.getbName());
        System.out.println("Book AuthorName:" + book.getbAuthor());

        Issue issue= session.get(Issue.class,1);
        System.out.println("Issue Id"+issue.getIssueId());
        System.out.println("Issue Date"+issue.getIssueDate());
        System.out.println("Return Date"+issue.getReturnDate());

        session.getTransaction().commit();

        session.close();
        factory.close();
    }
}