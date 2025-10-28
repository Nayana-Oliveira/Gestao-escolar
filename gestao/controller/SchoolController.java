package com.example.gestao.controller;

import com.example.gestao.model.entities.Grade;
import com.example.gestao.model.entities.SchoolClass;
import com.example.gestao.model.entities.Student;
import com.example.gestao.model.persistence.PersistenceService;
import com.example.gestao.model.persistence.SchoolDatabase;
import com.example.gestao.view.ConsoleView;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class SchoolController {

    private final ConsoleView view;
    private final PersistenceService persistenceService;
    private final SchoolDatabase database;
    private long nextStudentId;
    private long nextClassId;

    public SchoolController() {
        this.view = new ConsoleView();
        this.persistenceService = new PersistenceService();
        this.database = persistenceService.loadDatabase();
        this.nextStudentId = database.getStudents().stream()
                .mapToLong(Student::getId)
                .max().orElse(0) + 1;
        this.nextClassId = database.getClasses().stream()
                .mapToLong(SchoolClass::getId)
                .max().orElse(0) + 1;
    }

    public void run() {
        boolean running = true;
        while (running) {
            int choice = view.showMainMenu();
            switch (choice) {
                case 1:
                    handleStudentMenu();
                    break;
                case 2:
                    handleClassMenu();
                    break;
                case 3:
                    handleReportMenu();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    view.showMessage("Opção inválida.");
            }
        }
        saveAndExit();
    }

    private void handleStudentMenu() {
        boolean running = true;
        while (running) {
            int choice = view.showStudentMenu();
            switch (choice) {
                case 1:
                    registerStudent();
                    break;
                case 2:
                    launchGrade();
                    break;
                case 3:
                    view.listAllStudents(database.getStudents());
                    break;
                case 9:
                    running = false;
                    break;
                default:
                    view.showMessage("Opção inválida.");
            }
        }
    }

    private void handleClassMenu() {
        boolean running = true;
        while (running) {
            int choice = view.showClassMenu();
            switch (choice) {
                case 1:
                    registerClass();
                    break;
                case 2:
                    addStudentToClass();
                    break;
                case 3:
                    view.listAllClasses(database.getClasses());
                    break;
                case 9:
                    running = false;
                    break;
                default:
                    view.showMessage("Opção inválida.");
            }
        }
    }

    private void handleReportMenu() {
        boolean running = true;
        while (running) {
            int choice = view.showReportMenu();
            switch (choice) {
                case 1:
                    showStudentReport();
                    break;
                case 2:
                    showClassReport();
                    break;
                case 9:
                    running = false;
                    break;
                default:
                    view.showMessage("Opção inválida.");
            }
        }
    }

    private void registerStudent() {
        String name = view.promptString("Digite o nome do aluno:");
        Student student = new Student(nextStudentId++, name);
        database.getStudents().add(student);
        view.showMessage("Aluno cadastrado com sucesso! ID: " + student.getId());
    }

    private void launchGrade() {
        long studentId = view.promptLong("Digite o ID do aluno:");
        Optional<Student> studentOpt = findStudentById(studentId);

        if (studentOpt.isEmpty()) {
            view.showMessage("Erro: Aluno não encontrado.");
            return;
        }

        String discipline = view.promptString("Digite o nome da disciplina:");
        double value = view.promptDouble("Digite a nota (ex: 8,5):");

        Grade grade = new Grade(discipline, value);
        studentOpt.get().addGrade(grade);
        view.showMessage("Nota lançada com sucesso.");
    }

    private void registerClass() {
        String className = view.promptString("Digite o nome da turma (ex: 3o Ano A):");
        SchoolClass schoolClass = new SchoolClass(nextClassId++, className);
        database.getClasses().add(schoolClass);
        view.showMessage("Turma cadastrada com sucesso! ID: " + schoolClass.getId());
    }

    private void addStudentToClass() {
        long classId = view.promptLong("Digite o ID da turma:");
        Optional<SchoolClass> classOpt = findClassById(classId);

        if (classOpt.isEmpty()) {
            view.showMessage("Erro: Turma não encontrada.");
            return;
        }

        long studentId = view.promptLong("Digite o ID do aluno:");
        Optional<Student> studentOpt = findStudentById(studentId);

        if (studentOpt.isEmpty()) {
            view.showMessage("Erro: Aluno não encontrado.");
            return;
        }

        classOpt.get().addStudentId(studentId);
        view.showMessage("Aluno adicionado à turma com sucesso.");
    }

    private void showStudentReport() {
        long studentId = view.promptLong("Digite o ID do aluno:");
        Optional<Student> studentOpt = findStudentById(studentId);

        if (studentOpt.isPresent()) {
            view.displayStudentReport(studentOpt.get());
        } else {
            view.showMessage("Erro: Aluno não encontrado.");
        }
    }

    private void showClassReport() {
        long classId = view.promptLong("Digite o ID da turma:");
        Optional<SchoolClass> classOpt = findClassById(classId);

        if (classOpt.isEmpty()) {
            view.showMessage("Erro: Turma não encontrada.");
            return;
        }

        SchoolClass schoolClass = classOpt.get();
        List<Student> studentsInClass = schoolClass.getStudentIds().stream()
                .map(this::findStudentById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toList());

        view.displayClassReport(schoolClass, studentsInClass);
    }

    private Optional<Student> findStudentById(long id) {
        return database.getStudents().stream()
                .filter(s -> s.getId() == id)
                .findFirst();
    }

    private Optional<SchoolClass> findClassById(long id) {
        return database.getClasses().stream()
                .filter(c -> c.getId() == id)
                .findFirst();
    }

    private void saveAndExit() {
        persistenceService.saveDatabase(database);
        view.showMessage("Dados salvos. Saindo...");
        view.close();
    }
}