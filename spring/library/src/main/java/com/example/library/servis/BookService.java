package com.example.library.servis;


import com.example.library.dto.BookDTO;
import com.example.library.exp.AppBadRequestException;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookService {


    private List<BookDTO> list=new ArrayList<>();

    public BookService() {
        BookDTO bookDTO=new BookDTO();
        bookDTO.setAuthor("G'afur G'ulom");
        bookDTO.setDate(LocalDate.now());
        bookDTO.setTitle("Shum bola");
        bookDTO.setId(UUID.randomUUID().toString());
    }


    public BookDTO createBook( BookDTO dto){

        if(dto.getTitle()==null||dto.getTitle().isBlank()){
            throw new AppBadRequestException("Title is empty");
        }
        if(dto.getAuthor()==null||dto.getAuthor().isBlank()){
            throw new AppBadRequestException("Author is empty");
        }
        dto.setId(UUID.randomUUID().toString());
        list.add(dto);
        return dto;
    }



    public List<BookDTO> getList(){
        return list;
    }


    public BookDTO getById( String id){

        for (BookDTO bookDTO : list) {
            if(bookDTO.getId().equals(id)){
                return bookDTO;
            }
        }
        throw new AppBadRequestException("Book id not found");
    }


    public boolean delete(String  id){
        BookDTO id1 = getById(id);
        list.remove(id1);
        return true;
    }


    public boolean update( String  id, BookDTO dto){

        BookDTO book = getById(id);
        book.setAuthor(dto.getAuthor());
        book.setDate(dto.getDate());
        book.setTitle(dto.getTitle());
        return true;
    }

}
