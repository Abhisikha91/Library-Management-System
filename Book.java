package com.example;

import javax.persistence.*;

@Entity
@Table(name="book")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bid;

    @Column(name="b_name")
    private String bName;

    @Column(name="b_author")
    private String bAuthor;

    public Book(){}

    public Book(String bName, String bAuthor){
        this.bName = bName;
        this.bAuthor = bAuthor;
    }

    public int getBid() {
        return bid;
    }

    public String getbName() {
        return bName;
    }

    public void setbName(String bName) {
        this.bName = bName;
    }

    public String getbAuthor() {
        return bAuthor;
    }

    public void setbAuthor(String bAuthor) {
        this.bAuthor = bAuthor;
    }
}