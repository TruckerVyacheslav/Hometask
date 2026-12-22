package ru.aston.hometask;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

public class StudentParser {
    private final ObjectMapper mapper;


    public StudentParser() {
        mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
    }

    public void writeFile(OutputStream stream, List<Student> students) throws ParserException {
        try {
            mapper.writeValue(stream, students);
        } catch (IOException e) {
            throw new ParserException("Ошибка при записи студентов: " + e.getMessage(), e);
        }

    }

    public List<Student> readFile(InputStream stream) throws ParserException {
        try {
            return mapper.readValue(stream, new TypeReference<>() {
            });
        } catch (IOException e) {
            throw new ParserException("Ошибка при чтении студентов: " + e.getMessage(), e);
        }
    }
}
