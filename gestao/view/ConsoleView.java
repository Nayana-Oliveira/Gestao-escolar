package com.example.gestao.view;

import com.example.gestao.model.entities.SchoolClass;
import com.example.gestao.model.entities.Student;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner;

    public ConsoleView() {
        this.scanner = new Scanner(System.in);
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public int showMainMenu() {
        System.out.println("\n--- Sistema de Gestão Escolar ---");
        System.out.println("1. Gerenciar Alunos");
        System.out.println("2. Gerenciar Turmas");
        System.out.println("3. Gerar Relatórios");
        System.out.println("0. Salvar e Sair");
        System.out.print("Escolha uma opção: ");
        return readInt();
    }

    public int showStudentMenu() {
        System.out.println("\n--- Gerenciar Alunos ---");
        System.out.println("1. Cadastrar Novo Aluno");
        System.out.println("2. Lançar Nota para Aluno");
        System.out.println("3. Listar Todos os Alunos");
        System.out.println("9. Voltar");
        System.out.print("Escolha uma opção: ");
        return readInt();
    }

    public int showClassMenu() {
        System.out.println("\n--- Gerenciar Turmas ---");
        System.out.println("1. Cadastrar Nova Turma");
        System.out.println("2. Adicionar Aluno à Turma");
        System.out.println("3. Listar Todas as Turmas");
        System.out.println("9. Voltar");
        System.out.print("Escolha uma opção: ");
        return readInt();
    }

    public int showReportMenu() {
        System.out.println("\n--- Gerar Relatórios ---");
        System.out.println("1. Relatório de Aluno (Boletim)");
        System.out.println("2. Relatório de Turma (Médias)");
        System.out.println("9. Voltar");
        System.out.print("Escolha uma opção: ");
        return readInt();
    }

    public String promptString(String message) {
        System.out.print(message + " ");
        return scanner.nextLine();
    }

    public long promptLong(String message) {
        while (true) {
            try {
                System.out.print(message + " ");
                long value = scanner.nextLong();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Digite um número.");
                scanner.nextLine();
            }
        }
    }

    public double promptDouble(String message) {
        while (true) {
            try {
                System.out.print(message + " ");
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Erro: Entrada inválida. Digite um número (ex: 8,5).");
                scanner.nextLine();
            }
        }
    }

    private int readInt() {
        while (true) {
            try {
                int choice = scanner.nextInt();
                scanner.nextLine();
                return choice;
            } catch (InputMismatchException e) {
                System.out.println("Erro: Opção inválida. Digite um número.");
                scanner.nextLine();
                System.out.print("Escolha uma opção: ");
            }
        }
    }

    public void displayStudentReport(Student student) {
        System.out.println("\n--- Boletim do Aluno ---");
        System.out.println("ID: " + student.getId());
        System.out.println("Nome: " + student.getName());
        System.out.println("Notas:");
        if (student.getGrades().isEmpty()) {
            System.out.println("  Nenhuma nota lançada.");
        } else {
            student.getGrades().forEach(grade ->
                    System.out.println("  - " + grade.getDiscipline() + ": " + String.format("%.1f", grade.getValue()))
            );
        }
        System.out.println("------------------------");
        System.out.printf("Média Final: %.2f\n", student.getAverage());
        System.out.println("Situação: " + student.getApprovalStatus());
        System.out.println("------------------------");
    }

    public void displayClassReport(SchoolClass schoolClass, List<Student> students) {
        System.out.println("\n--- Relatório da Turma: " + schoolClass.getClassName() + " ---");
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado nesta turma.");
            return;
        }

        for (Student student : students) {
            System.out.printf("  - ID: %d | Nome: %-20s | Média: %-5.2f | Situação: %s\n",
                    student.getId(),
                    student.getName(),
                    student.getAverage(),
                    student.getApprovalStatus()
            );
        }
        System.out.println("---------------------------------");
    }

    public void listAllStudents(List<Student> students) {
        System.out.println("\n--- Lista de Todos os Alunos ---");
        if (students.isEmpty()) {
            System.out.println("Nenhum aluno cadastrado.");
            return;
        }
        students.forEach(System.out::println);
    }

    public void listAllClasses(List<SchoolClass> classes) {
        System.out.println("\n--- Lista de Todas as Turmas ---");
        if (classes.isEmpty()) {
            System.out.println("Nenhuma turma cadastrada.");
            return;
        }
        classes.forEach(System.out::println);
    }

    public void close() {
        scanner.close();
    }
}