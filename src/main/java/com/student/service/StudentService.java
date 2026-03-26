package com.student.service;
import java.util.*;
import java.util.stream.Collectors;

import com.student.exception.InvalidMarksException;
import com.student.model.Student;

public class StudentService {
 List<Student>students=new ArrayList<>();
 
 public void addStudent(Student student) throws InvalidMarksException {
     if (student.getMarks() < 0 || student.getMarks() > 100) {
         throw new InvalidMarksException("Marks should be between 0 and 100");
     }
     students.add(student);
 }
 public void displayAll() {
	 for(Student s : students) {
		    System.out.println(s);
		}
 }

 
 public void studentsAbove70() {
     students.stream()
             .filter(s -> s.getMarks() > 70);
           for(Student s : students) {
    	    System.out.println(s);
    	}
 }

 
 public void groupByCourse() {
     Map<String, List<Student>> grouped =
             students.stream().collect(Collectors.groupingBy(Student::getCourse));

     grouped.forEach((course, list) -> {
         System.out.println("Course: " + course);
         list.forEach(System.out::println);
     });
 }

 
 public void sortByMarks() {
     students.stream()
             .sorted((s1, s2) -> s2.getMarks() - s1.getMarks());
     for(Student s : students) {
    	    System.out.println(s);
    	}
 }
}
