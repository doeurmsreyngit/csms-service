package com.example.assessment1.controller;

import com.example.assessment1.entity.Course;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/course")
public class CourseController {
    public static ArrayList<Course> courseArrayList = new ArrayList<>();

    @RequestMapping("/add-course")
    @ResponseBody
    public String addStudent(@RequestBody Course course) {
        courseArrayList.add(
                course
        );
        return "Add course success!";
    }

    @RequestMapping("/update-course")
    @ResponseBody
    public String updateStudent(@RequestBody Course course) {
        for(Course c : courseArrayList) {
            if (c.getId()== course.getId()) {
                c.setDescription(course.getDescription());
                c.setName(course.getName());
            }
        }
        return "Updated course success!";
    }

    @RequestMapping("/delete-course/{id}")
    @ResponseBody
    public String deleteStudent(@PathVariable Long id) {
        for(Course c : courseArrayList) {
            if (c.getId() == id) {
                courseArrayList.remove(c);
            }
        }
        return "Deleted course success!";
    }

    @RequestMapping("/find-course-by-id/{id}")
    @ResponseBody
    public Course findStudentById(@PathVariable Long id) {
        Course course = new Course();
        for(Course c : courseArrayList) {
            if (c.getId() == id) {
                course = c;
            }
        }
        return course;
    }

    @RequestMapping("/find-all-course")
    @ResponseBody
    public List<Course> findAllStudent() {
        return courseArrayList;
    }
}
