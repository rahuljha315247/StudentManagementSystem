package com.sms.model;

//-------- Student Entity (Encapsulation + Inheritance) --------
public class Student extends Person {
 private String course;
 private double marks;

 public Student(int id, String name, int age, String course, double marks) {
     super(id, name, age);
     this.course = course;
     this.marks = marks;
 }

 public String getCourse() { return course; }
 public double getMarks() { return marks; }

 public void setCourse(String course) { this.course = course; }
 public void setMarks(double marks) { this.marks = marks; }

 @Override
 public String toString() {
     return "ID: " + id + ", Name: " + name + ", Age: " + age +
            ", Course: " + course + ", Marks: " + marks;
 }
}

