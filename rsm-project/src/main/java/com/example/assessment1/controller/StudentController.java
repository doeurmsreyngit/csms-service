package com.example.assessment1.controller;

import com.example.assessment1.entity.Student;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/student")
public class StudentController {
    public static ArrayList<Student> studentArrayList = new ArrayList<>();

    @RequestMapping("/add-student")
    @ResponseBody
    public String addStudent(@RequestBody Student student) {
        studentArrayList.add(
                student
        );
        return "Add student success!";
    }

    @RequestMapping("/update-student")
    @ResponseBody
    public String updateStudent(@RequestBody Student student) {
       for(Student s : studentArrayList) {
           if (s.getId() == student.getId()) {
               s.setDob(student.getDob());
               s.setEmail(student.getEmail());
               s.setFirstName(student.getFirstName());
               s.setFirstName(student.getLastName());
               s.setCardId(student.getCardId());
               s.setCourses(student.getCourses());
           }
       }
        return "Updated student success!";
    }

    @RequestMapping("/delete-student/{id}")
    @ResponseBody
    public String deleteStudent(@PathVariable Long id) {
        for(Student s : studentArrayList) {
            if (s.getId() == id) {
                studentArrayList.remove(s);
            }
        }
        return "Deleted student success!";
    }

    @RequestMapping("/find-student-by-id/{id}")
    @ResponseBody
    public Student findStudentById(@PathVariable Long id) {
        Student student = new Student();
        for(Student s : studentArrayList) {
            if (s.getId() == id) {
                student = s;
            }
        }
        return student;
    }

    @RequestMapping("/find-all-student")
    @ResponseBody
    public List<Student> findAllStudent() {
        return studentArrayList;
    }
}
