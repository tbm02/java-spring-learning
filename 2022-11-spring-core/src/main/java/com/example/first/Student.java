package com.example.first;
public class Student{
    private int id;
    private String name;
    private Vehicle obj;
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
    public Vehicle getObj() {
        return obj;
    }
    public void setObj(Vehicle obj) {
        this.obj = obj;
    }
    public Student(int id, String name, Vehicle obj) {
        this.id = id;
        this.name = name;
        this.obj = obj;
    }
    public Student(){
    
    }
    @Override
    public String toString() {
        return "Student [id=" + id + ", name=" + name + ", ";
    }
    
}