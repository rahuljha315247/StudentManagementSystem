
package com.sms.service.impl;

import com.sms.model.Student;
import com.sms.service.StudentService;
import com.sms.exception.StudentNotFoundException;


//-------- Service Implementation (Polymorphism) --------
public class StudentServiceImpl implements StudentService {
 private Student[] students;
 private int count;

 public StudentServiceImpl(int capacity) {
     students = new Student[capacity];
     count = 0;
 }

 @Override
 public void addStudent(Student student) {
     if (count >= students.length) {
         System.out.println("Error: Student array is full.");
         return;
     }
     students[count++] = student;
     System.out.println("Student added successfully.");
 }

 @Override
 public void viewStudents() {
     if (count == 0) {
         System.out.println("No students available.");
         return;
     }
     for (int i = 0; i < count; i++) {
         System.out.println(students[i]);
     }
 }

 @Override
 public Student searchStudent(int id) throws StudentNotFoundException {
     for (int i = 0; i < count; i++) {
         if (students[i].getId() == id) {
             return students[i];
         }
     }
     throw new StudentNotFoundException("Student with ID " + id + " not found.");
 }

 @Override
 public void updateStudent(int id, Student updatedStudent) throws StudentNotFoundException {
     for (int i = 0; i < count; i++) {
         if (students[i].getId() == id) {
             students[i] = updatedStudent;
             System.out.println("Student updated successfully.");
             return;
         }
     }
     throw new StudentNotFoundException("Student with ID " + id + " not found.");
 }

 @Override
 public void deleteStudent(int id) throws StudentNotFoundException {
     for (int i = 0; i < count; i++) {
         if (students[i].getId() == id) {
             for (int j = i; j < count - 1; j++) {
                 students[j] = students[j + 1];
             }
             students[--count] = null;
             System.out.println("Student deleted successfully.");
             return;
         }
     }
     throw new StudentNotFoundException("Student with ID " + id + " not found.");
 }
}


