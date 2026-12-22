package ru.aston.hometask;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

public class StreamTest {
    static final String fileName = "students.json";
    static final int BOOK_YEAR_FILTER = 2000;
    static final int BOOK_FILTER_SIZE = 3;


    @Test
    public void streamTest() {
        StudentParser parser = new StudentParser();
        List<Student> students;

        try (InputStream inputStream = StreamTest.class.getClassLoader().getResourceAsStream(fileName)) {
            students = parser.readFile(inputStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        students.stream()
                .peek(System.out::println)
                .map(Student::books)
                .flatMap(Collection::stream)
                .sorted(Comparator.comparingInt(Book::pages))
                .distinct()
                .filter((book) -> book.releaseDate().getYear() > BOOK_YEAR_FILTER)
                .limit(BOOK_FILTER_SIZE)
                .map((book) -> book.releaseDate().getYear())
                .findFirst()
                .ifPresentOrElse(System.out::println, () -> System.out.println("Книг, выпущенных после 2000 нет!"));
    }
}
