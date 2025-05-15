package com.example.assessment1.entity;

import lombok.*;

import java.util.ArrayList;
import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Student {
    private Long id;
    private String firstName;
    private String lastName;
    private Date dob;
    private String email;
    private CardId cardId;
    private ArrayList<Course> courses;
}
