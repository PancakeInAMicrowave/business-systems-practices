package ru.edu.pr08;
public class ClientCsvParser {
    public ClientDraft parse(String line, int lineNumber) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Пустая строка");
        }
        String[] parts = line.split(",", -1);
        if (parts.length != 3) {
            throw new IllegalArgumentException(
                "В строке должно быть ровно 3 поля"
            );
        }

        String inn = parts[0].trim();
        String name = parts[1].trim();
        String email = parts[2].trim();

        return new ClientDraft(inn, name, email);
    }
}