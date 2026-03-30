package org.example.librarymanagement.book;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.librarymanagement.Enum.BookStatus;
import org.example.librarymanagement.reader.Reader;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private String genre;

    @Enumerated(EnumType.STRING)
    private BookStatus status;

    @ManyToOne
    @JsonBackReference
    private Reader reader;
}