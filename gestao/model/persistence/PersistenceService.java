package com.example.gestao.model.persistence;

import java.io.*;

public class PersistenceService {

    private static final String DATABASE_FILE = "school.dat";

    public SchoolDatabase loadDatabase() {
        try (FileInputStream fis = new FileInputStream(DATABASE_FILE);
             ObjectInputStream ois = new ObjectInputStream(fis)) {
            return (SchoolDatabase) ois.readObject();
        } catch (FileNotFoundException e) {
            System.out.println("Nenhum banco de dados encontrado. Criando um novo.");
            return new SchoolDatabase();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Erro ao carregar o banco de dados: " + e.getMessage());
            return new SchoolDatabase();
        }
    }

    public void saveDatabase(SchoolDatabase database) {
        try (FileOutputStream fos = new FileOutputStream(DATABASE_FILE);
             ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(database);
        } catch (IOException e) {
            System.err.println("Erro ao salvar o banco de dados: " + e.getMessage());
        }
    }
}