package com.example.gestao.model.entities;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SchoolClass implements Serializable {
    private static final long serialVersionUID = 1L;

    private long id;
    private String className;
    private List<Long> studentIds;

    public SchoolClass(long id, String className) {
        this.id = id;
        this.className = className;
        this.studentIds = new ArrayList<>();
    }

    public long getId() {
        return id;
    }

    public String getClassName() {
        return className;
    }

    public List<Long> getStudentIds() {
        return studentIds;
    }

    public void addStudentId(long studentId) {
        if (!studentIds.contains(studentId)) {
            studentIds.add(studentId);
        }
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Turma: " + className + " (" + studentIds.size() + " alunos)";
    }
}