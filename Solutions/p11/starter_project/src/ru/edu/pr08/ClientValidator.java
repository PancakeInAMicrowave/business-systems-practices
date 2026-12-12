package ru.edu.pr08;
import java.util.*;
public class ClientValidator {
    public List<String> validate(ClientDraft d) {
        List<String> errors = new ArrayList<>();
        if (d == null) {
            errors.add("Empty data");
            return errors;
        }
        if (d.inn() == null || !d.inn().matches("\\d{12}")) {
            errors.add("INN must contain 12 numbers");
        }
        if (d.name() == null || d.name().isBlank() || d.name().length() > 15) {
            errors.add("Name musn't be empty");
        }
        if (d.email() == null ||
            !d.email().matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            errors.add("Email isn't valid");
        }
        return errors;
    }
}