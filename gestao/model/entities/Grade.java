package com.example.gestao.model.entities;

import java.io.Serializable;

public class Grade implements Serializable {
    private static final long serialVersionUID = 1L;

    private String discipline;
    private double value;

    public Grade(String discipline, double value) {
        this.discipline = discipline;
        this.value = value;
    }

    public String getDiscipline() {
        return discipline;
    }

    public double getValue() {
        return value;
    }

    @Override
    public String toString() {
        return discipline + ": " + String.format("%.1f", value);
    }
}