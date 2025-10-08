package com.spring.tpo08.Model;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Repository
public class CodeStorageService {
    private static final Path STORAGE_DIR = Paths.get("saved_codes");

    @PostConstruct
    public void init() throws IOException {
        Files.createDirectories(STORAGE_DIR);
        startCleanerThread();
    }

    public boolean saveCode(FormattedCode code) {
        Path file = STORAGE_DIR.resolve(code.getId() + ".ser");
        if (Files.exists(file)) return false;

        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(file))) {
            oos.writeObject(code);
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Optional<FormattedCode> findById(String id) {
        Path file = STORAGE_DIR.resolve(id + ".ser");

        if (!Files.exists(file)) return Optional.empty();

        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(file))) {
            FormattedCode code = (FormattedCode) ois.readObject();

            if (code.isExpired()) {
                Files.delete(file);
                return Optional.empty();
            }

            return Optional.of(code);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    private void startCleanerThread() {
        new Thread(() -> {
            try {
                while (true) {
                    Files.list(STORAGE_DIR)
                            .filter(path -> path.toString().endsWith(".ser"))
                            .forEach(path -> {
                                try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
                                    FormattedCode code = (FormattedCode) ois.readObject();
                                    if (code.isExpired()) {
                                        Files.delete(path);
                                    }
                                } catch (Exception ignored) {
                                }
                            });

                    Thread.sleep(1000);
                }
            } catch (InterruptedException | IOException e) {
                e.printStackTrace();
            }
        }, "FileCleaner").start();
    }

    public List<FormattedCode> getAllActiveCodes() {
        List<FormattedCode> result = new ArrayList<>();
        try {
            Files.list(STORAGE_DIR)
                    .filter(path -> path.toString().endsWith(".ser"))
                    .forEach(path -> {
                        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
                            FormattedCode code = (FormattedCode) ois.readObject();
                            if (!code.isExpired()) {
                                result.add(code);
                            }
                        } catch (Exception ignored) {
                        }
                    });
        } catch (IOException e) {
            e.printStackTrace();
        }
        return result;
    }
}
