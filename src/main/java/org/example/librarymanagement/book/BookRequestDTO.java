package org.example.librarymanagement.book;

import lombok.Data;

@Data
public class BookRequestDTO {
    private String title;
    private String author;
    private String genre;
}