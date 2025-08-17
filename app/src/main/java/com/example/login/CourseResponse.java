package com.example.login;

import java.util.List;

public class CourseResponse {
    private boolean success;
    private String message;
    private List<Course> courses;

    // Constructor vacío
    public CourseResponse() {}

    // Getters y Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public List<Course> getCourses() { return courses; }
    public void setCourses(List<Course> courses) { this.courses = courses; }
}