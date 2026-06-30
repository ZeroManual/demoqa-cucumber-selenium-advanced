package com.demoqa.types;

public class FormData {
    private final String firstName;
    private final String lastName;
    private final Gender gender;
    private final String mobile;
    private final String subject;
    private final String hobby;

    public FormData(String firstName, String lastName, Gender gender, String mobile, String subject, String hobby) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.mobile = mobile;
        this.subject = subject;
        this.hobby = hobby;
    }

    public String firstName() {
        return firstName;
    }

    public String lastName() {
        return lastName;
    }

    public Gender gender() {
        return gender;
    }

    public String mobile() {
        return mobile;
    }

    public String subject() {
        return subject;
    }

    public String hobby() {
        return hobby;
    }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
