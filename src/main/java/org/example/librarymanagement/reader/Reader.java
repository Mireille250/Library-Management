package org.example.librarymanagement.reader;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.librarymanagement.book.Book;


import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Reader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "the name must not be blank")
    private String name;
    @Email
    private String email;
    private String phone_number;

    @OneToMany(mappedBy = "reader", cascade = CascadeType.ALL)
    @JsonManagedReference
    private List<Book> books;
}