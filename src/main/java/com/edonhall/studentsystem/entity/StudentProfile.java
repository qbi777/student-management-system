package com.edonhall.studentsystem.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String biography;
    private String dateOfBirth;
    private String address;
    private String emergencyContact;

    @OneToOne
    @JoinColumn(name = "student_id")
    private Student student;

    public StudentProfile() {}

    public Long getId() {
        return id;
    }

    public String getBiography() {
        return biography;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getAddress() {
        return address;
    }

    public String getEmergencyContact() {
        return emergencyContact;
    }

    public Student getStudent() {
        return student;
    }
}
