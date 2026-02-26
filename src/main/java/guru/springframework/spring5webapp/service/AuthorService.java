/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package guru.springframework.spring5webapp.service;

import guru.springframework.spring5webapp.domain.Author;

/**
 *
 * @author miron.maksymiuk
 */
public interface AuthorService {
    
    public Iterable<Author> findAll();
}
