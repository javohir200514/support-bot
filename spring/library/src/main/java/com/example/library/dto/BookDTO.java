package com.example.library.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;


@Getter
@Setter
public class BookDTO {

    private String  id;
    private String title;
    private String author;
    private LocalDate date;


}
