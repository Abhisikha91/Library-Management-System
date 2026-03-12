package com.example;
import javax.persistence.*;

@Entity
@Table(name="user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="roll_no")
    private int rollNo;

    private String name;

    public User(){}

    public User(int rollNo, String name){
        this.rollNo = rollNo;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public int getRollNo() {
        return rollNo;
    }

    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}