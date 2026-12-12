package ru.edu.pr08;

import java.nio.file.*;
import java.io.*;
import java.util.*;

public class ClientImporter {
    private final ClientCsvParser parser = new ClientCsvParser();
    private final ClientValidator validator = new ClientValidator();
    private final ClientRepository repository;
    public ClientImporter(ClientRepository r) {
        repository = r;
    }
    public ImportResult importFile(Path path) throws IOException {
        ImportResult result = new ImportResult();
        try (BufferedReader reader = Files.newBufferedReader(path)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {

                lineNumber++;

                try {
                    ClientDraft draft = parser.parse(line, lineNumber);

                    List<String> errors = validator.validate(draft);

                    if (!errors.isEmpty()) {

                        for (String error : errors) {
                            result.addError(
                                new ImportError(lineNumber, error)
                            );
                        }

                        continue;
                    }

                    Client client = new Client(
                        draft.inn(),
                        draft.name(),
                        draft.email()
                    );

                    repository.save(client);

                    result.addAccepted();

                } catch (IllegalArgumentException e) {

                    result.addError(
                        new ImportError(lineNumber, e.getMessage())
                    );
                }
            }
        }
        return result;
    }
}