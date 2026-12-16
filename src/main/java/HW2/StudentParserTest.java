package HW2;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.junit.jupiter.api.*;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

public class StudentParserTest {
    private static StudentParser testParser;
    private static final String testFile = "Test.txt";
    private static final ArrayList<Student> studentList = new ArrayList<>();
    private static final Book[] testBooks = new Book[]{
            new Book("1984", LocalDate.of(1949, 1, 1), 328),
            new Book("Dune", LocalDate.of(1965, 1, 1), 688)
    };

    @BeforeAll
    static void setup() {
        Path path = Path.of(testFile);
        testParser = new StudentParser(testFile);

        studentList.add(new Student("Alan", new ArrayList<>()));
        studentList.get(0).books.add(testBooks[0]);
        studentList.add(new Student("Gary", new ArrayList<>()));
        studentList.get(1).books.add(testBooks[1]);
        studentList.add(new Student("Nick", new ArrayList<>()));
        studentList.get(2).books.add(testBooks[0]);
        studentList.get(2).books.add(testBooks[1]);

        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        try {
            mapper.writerWithDefaultPrettyPrinter().writeValue(path.toFile(), studentList);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении тестового файла: " + e.getMessage());
        }
    }

    @Test
    public void readTest() {
        ArrayList<Student> readStudents = testParser.readFile();

        assert (readStudents.toString().equals(studentList.toString()));

    }

    @Test
    public void writeTest() {
        StudentParser parser = new StudentParser("students.txt");
        StudentListGenerator generator = new StudentListGenerator();

        ArrayList<Student> students = generator.GenerateStudentList();
        parser.writeFile(students);

        assert (parser.readFile().toString().equals(students.toString()));
    }
}
