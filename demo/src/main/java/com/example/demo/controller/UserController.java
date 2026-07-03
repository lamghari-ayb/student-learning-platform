package com.example.demo.controller;

import com.example.demo.entity.Course;
import com.example.demo.entity.user;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {


    private final UserRepository userRepository;
    private final CourseRepository courseRepository;

    public UserController(UserRepository userRepository,
                          CourseRepository courseRepository) {
        this.userRepository = userRepository;
        this.courseRepository = courseRepository;
    }

    @GetMapping
    public List<user> getAllUsers() {
        return userRepository.findAll();
    }

    @PostMapping
    public user addUser(@RequestBody user user) {
        return userRepository.save(user);
    }

    @GetMapping("/{id}")
    public user getUserById(@PathVariable Long id) {
        return userRepository.findById(id).orElseThrow();
    }

    @PutMapping("/{id}")
    public user updateUser(@PathVariable Long id, @RequestBody user newUser) {

        user user = userRepository.findById(id).orElseThrow();

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        user.setPassword(newUser.getPassword());
        user.setRole(newUser.getRole());
        user.setApproved(newUser.getApproved());

        return userRepository.save(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userRepository.deleteById(id);
    }

    @PostMapping("/{studentId}/professors/{professorId}")
    public user addProfessorToStudent(
            @PathVariable Long studentId,
            @PathVariable Long professorId) {

        user student = userRepository.findById(studentId).orElseThrow();
        user professor = userRepository.findById(professorId).orElseThrow();

        student.getProfessors().add(professor);

        return userRepository.save(student);
    }

    @GetMapping("/{studentId}/professors")
    public List<user> getStudentProfessors(@PathVariable Long studentId) {

        user student = userRepository.findById(studentId).orElseThrow();

        return student.getProfessors();
    }

    @GetMapping("/professors/{professorId}/students")
    public List<user> getProfessorStudents(@PathVariable Long professorId) {

        return userRepository.findAll()
                .stream()
                .filter(u -> u.getProfessors().stream()
                        .anyMatch(p -> p.getId().equals(professorId)))
                .toList();
    }

    @GetMapping("/{studentId}/courses")
    public List<Course> getStudentCourses(@PathVariable Long studentId) {

        user student = userRepository.findById(studentId).orElseThrow();

        List<Course> courses = new ArrayList<>();

        for (user professor : student.getProfessors()) {
            courses.addAll(courseRepository.findByProfessorId(professor.getId()));
        }

        return courses;
    }


}
