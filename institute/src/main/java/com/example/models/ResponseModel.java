package com.example.institute.models;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResponseModel {

    private String name;
    private String email;
    private List<Student> etudiants;
}