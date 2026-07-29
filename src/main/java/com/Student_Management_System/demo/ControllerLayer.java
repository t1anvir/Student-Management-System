package com.Student_Management_System.demo;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class ControllerLayer {

    private final ServiceLayer serviceLayer;

    public ControllerLayer(ServiceLayer serviceLayer) {
        this.serviceLayer = serviceLayer;
    }

    @PostMapping
    public Model createStudent(@RequestBody Model student) {
        return serviceLayer.addStudent(student);
    }

    @GetMapping
    public List<Model> fetchAllStudents() {
        return serviceLayer.getAllStudents();
    }

    @GetMapping("/{id}")
    public Model fetchStudent(@PathVariable Long id) {
        return serviceLayer.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Model editStudent(@PathVariable Long id,
                             @RequestBody Model updatedStudent) {
        return serviceLayer.updateStudent(id, updatedStudent);
    }

    @DeleteMapping("/{id}")
    public String removeStudent(@PathVariable Long id) {
        return serviceLayer.deleteStudent(id);
    }
}
