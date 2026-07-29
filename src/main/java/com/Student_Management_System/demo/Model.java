package com.Student_Management_System.demo;

public class Model {
    private Long studentId;
    private String fullName;
    private String deptName;
    private String emailAddress;
    private Integer studentAge;
    private Double studentCgpa;

    public Model() {
    }

    public Model(Long studentId, String fullName, String deptName,
                 String emailAddress, Integer studentAge, Double studentCgpa) {

        this.studentId = studentId;
        this.fullName = fullName;
        this.deptName = deptName;
        this.emailAddress = emailAddress;
        this.studentAge = studentAge;
        this.studentCgpa = studentCgpa;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) {
        this.emailAddress = emailAddress;
    }

    public Integer getStudentAge() {
        return studentAge;
    }

    public void setStudentAge(Integer studentAge) {
        if (studentAge != null && studentAge > 0) {
            this.studentAge = studentAge;
        }
    }

    public Double getStudentCgpa() {
        return studentCgpa;
    }

    public void setStudentCgpa(Double studentCgpa) {
        if (studentCgpa != null && studentCgpa >= 0.0 && studentCgpa <= 4.0) {
            this.studentCgpa = studentCgpa;
        }
    }

}
