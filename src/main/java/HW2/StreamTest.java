package HW2;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamTest {

    @Test
    public void streamTest() {
        StudentParser parser = new StudentParser("students.txt");
        List<Student> students = parser.readFile();

        Optional<LocalDate> answer = students.stream().map(student -> student.books).flatMap(Collection::stream)
                    .sorted(Comparator.comparingInt(book -> book.releaseDate().getYear()))
                    .distinct().filter((book) -> book.releaseDate().getYear() > 2000).limit(3)
                    .map(Book::releaseDate).findAny();
        if (answer.isEmpty()) {
            System.out.println("Нет книг, позже 2000 года!");
        } else {
            System.out.println(answer.get().getYear());
        }
    }
}
