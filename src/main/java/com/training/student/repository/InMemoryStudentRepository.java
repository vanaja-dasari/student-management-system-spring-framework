package com.training.student.repository;

import java.util.ArrayList;
import java.util.List;

import com.training.student.model.Student;
import org.springframework.stereotype.Repository;
@Repository
public class InMemoryStudentRepository implements StudentRepository {

    private final List<Student> students = new ArrayList<>();

    @Override
    public void save(Student student) {
        students.add(student);
    }

    @Override
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    @Override
    public Student findById(int id) {

        for (Student student : students) {

            if (student.getId() == id) {
                return student;
            }
        }

        return null;
    }

    @Override
    public boolean update(Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).getId() == updatedStudent.getId()) {

                students.set(i, updatedStudent);

                return true;
            }
        }

        return false;
    }

    @Override
    public boolean deleteById(int id) {

        return students.removeIf(
            student -> student.getId() == id
        );
    }
}