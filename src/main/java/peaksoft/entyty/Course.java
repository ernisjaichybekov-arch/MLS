package peaksoft.entyty;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "courses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Course {
    @Id
    @GeneratedValue(generator = "coursee_gen", strategy = GenerationType.SEQUENCE)
    @SequenceGenerator(name = "course_gen", sequenceName = "course_seq", allocationSize = 1)
    private Long id;
    private String title;
    private LocalDate startDate;
    private String description;

    @ManyToMany
    private List<Instructor> instructors;

    @OneToMany(mappedBy = "course")
    private List<Lesson> lessons;

    @ManyToMany
    private List<Student> students;

    public Course(String title, LocalDate start_date, String description) {
        this.title = title;
        this.startDate = start_date;
        this.description = description;
    }
}