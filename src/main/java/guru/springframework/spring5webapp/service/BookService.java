/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package guru.springframework.spring5webapp.service;

import guru.springframework.spring5webapp.domain.Book;
import org.springframework.stereotype.Service;

/**
 *
 * @author miron.maksymiuk
 */
public interface BookService {
    
    public Iterable<Book> findAll();
}
