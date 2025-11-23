package peaksoft.entyty;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "lessons")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Lesson {
    @Id
    @GeneratedValue(generator = "lesson_gen",strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "lesson_gen", sequenceName = "lesson_seq", allocationSize = 1)
    private Long id;
    private String title;
    private LocalDate publisher_date;
    private String description;
    @ManyToOne
    Course course;


    public Lesson(String title, LocalDate publisher_date, String description) {
        this.title = title;
        this.publisher_date = publisher_date;
        this.description = description;
    }
    public Lesson(String title, LocalDate publisher_date, String description,Course course) {
        this.title = title;
        this.publisher_date = publisher_date;
        this.description = description;
        this.course = course;
    }
}
