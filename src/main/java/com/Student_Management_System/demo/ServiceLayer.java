package com.Student_Management_System.demo;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ServiceLayer {
    private final List<Model> studentList = new ArrayList<>();
    private Long currentId = 1L;

    public Model addStudent(Model student) {
        student.setStudentId(currentId++);
        studentList.add(student);
        return student;
    }

    public List<Model> getAllStudents() {
        return studentList;
    }

    public Model getStudentById(Long id) {
        for (Model data : studentList) {
            if (data.getStudentId().equals(id)) {
                return data;
            }
        }
        return null;
    }

    public Model updateStudent(Long id, Model updatedStudent) {

        Model existingStudent = getStudentById(id);

        if (existingStudent != null) {
            existingStudent.setFullName(updatedStudent.getFullName());
            existingStudent.setDeptName(updatedStudent.getDeptName());
            existingStudent.setEmailAddress(updatedStudent.getEmailAddress());
            existingStudent.setStudentAge(updatedStudent.getStudentAge());
            existingStudent.setStudentCgpa(updatedStudent.getStudentCgpa());
        }

        return existingStudent;
    }

    public String deleteStudent(Long id) {

        Model existingStudent = getStudentById(id);

        if (existingStudent != null) {
            studentList.remove(existingStudent);
            return "Student deleted successfully";
        }

        return "Student not found!!";
    }

}
