package HW2;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class StudentParser {
    private final Path path;
    private final ObjectMapper mapper;


    public StudentParser(String filePath) {
        path = Path.of(filePath);
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public void writeFile(List<Student> students) {
        try (BufferedWriter writer = Files.newBufferedWriter(path)){
            mapper.writeValue(writer, students);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при записи файла студентов: " + e.getMessage());
        }

    }

    public ArrayList<Student> readFile() {
        try {
            String json = Files.readString(path);
            return mapper.readValue(json, new TypeReference<>() {});
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении файла студентов: " + e.getMessage());
        }
    }
}
