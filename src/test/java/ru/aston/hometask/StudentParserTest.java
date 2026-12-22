package ru.aston.hometask;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentParserTest {
    @TempDir
    static Path tempDir;
    static Path testJson;
    private static final List<Student> studentList = new ArrayList<>();
    private static final Book[] TEST_BOOKS = new Book[]{
            new Book("1984", LocalDate.of(1949, 1, 1), 328),
            new Book("Dune", LocalDate.of(1965, 1, 1), 688)
    };
    private static final String[] NAMES = {"Alan", "Gary", "Nick"};

    @BeforeAll
    static void setup() throws IOException {
        List<Book> books = new ArrayList<>();
        books.add(TEST_BOOKS[0]);
        studentList.add(new Student(NAMES[0], books));
        books.clear();
        books.add(TEST_BOOKS[1]);
        studentList.add(new Student(NAMES[1], books));
        books.clear();
        books.add(TEST_BOOKS[0]);
        books.add(TEST_BOOKS[1]);
        studentList.add(new Student(NAMES[2], books));

        testJson = tempDir.resolve("Test.json");
        Files.createFile(testJson);
    }

    @Test
    public void readTest() throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        StudentParser testParser = new StudentParser();
        List<Student> readStudents;
        try (InputStream stream = Files.newInputStream(testJson)) {
            mapper.writerWithDefaultPrettyPrinter().writeValue(testJson.toFile(), studentList);
            readStudents = testParser.readFile(stream);
        }

        assertEquals(
                readStudents.toString(),
                studentList.toString()
        );
    }

    @Test
    public void writeTest() throws IOException {
        StudentParser testParser = new StudentParser();

        try (OutputStream stream = Files.newOutputStream(testJson)) {
            testParser.writeFile(stream, studentList);
        }

        try (InputStream stream = Files.newInputStream(testJson)) {
            assertEquals(
                    studentList.toString(),
                    testParser.readFile(stream).toString()
            );
        }
    }
}


