package com.sms.model;

//-------- Base Entity (Inheritance) --------
abstract class Person {
 protected int id;
 protected String name;
 protected int age;

 public Person(int id, String name, int age) {
     this.id = id;
     this.name = name;
     this.age = age;
 }

 public int getId() { return id; }
 public String getName() { return name; }
 public int getAge() { return age; }

 public void setName(String name) { this.name = name; }
 public void setAge(int age) { this.age = age; }
}

