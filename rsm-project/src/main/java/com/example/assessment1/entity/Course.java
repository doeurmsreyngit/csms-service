package com.example.assessment1.entity;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Course {
    private Long id;
    private String name;
    private String description;
}
