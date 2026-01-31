package com.sms.service;

import com.sms.model.Student;
import com.sms.exception.StudentNotFoundException;


//-------- Abstraction (Interface) --------
public interface StudentService {
 void addStudent(Student student);
 void viewStudents();
 Student searchStudent(int id) throws StudentNotFoundException;
 void updateStudent(int id, Student updatedStudent) throws StudentNotFoundException;
 void deleteStudent(int id) throws StudentNotFoundException;
}

