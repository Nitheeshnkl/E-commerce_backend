package com.codewithmosh.store.practiceEntities;


import org.springframework.stereotype.Repository;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Teacher{
    @Id
    private int id;
    private String name;
    private int age;
    private String email;
    private String address;

    public Teacher()
    {

    }

    public Teacher(int i, String string, int j, String string2, String string3) {

        // TODO Auto-generated constructor stub
        this.id=i;
        this.name=string;
        this.age=j;
        this.email=string2;
        this.address=string3;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


}