package com.college;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        id = 101;
        name = "Java Programming";
        dateOfCompletion = "10-03-2026";
    }

    public String toString() {
        return "Certification ID: " + id +
               "\nCertification Name: " + name +
               "\nCompletion Date: " + dateOfCompletion;
    }
}