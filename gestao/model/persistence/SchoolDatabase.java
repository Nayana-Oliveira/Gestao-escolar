package com.example.gestao.model.persistence;

import com.example.gestao.model.entities.SchoolClass;
import com.example.gestao.model.entities.Student;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SchoolDatabase implements Serializable {
    private static final long serialVersionUID = 1L;

    private List<Student> students;
    private List<SchoolClass> classes;

    public SchoolDatabase() {
        this.students = new ArrayList<>();
        this.classes = new ArrayList<>();
    }

    public List<Student> getStudents() {
        return students;
    }

    public List<SchoolClass> getClasses() {
        return classes;
    }
}