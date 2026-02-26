/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guru.springframework.spring5webapp.service;

import guru.springframework.spring5webapp.domain.Author;
import guru.springframework.spring5webapp.repository.AuthorRepository;
import org.springframework.stereotype.Service;

/**
 *
 * @author miron.maksymiuk
 */
@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }
    
    @Override
    public Iterable<Author> findAll() {
        return this.authorRepository.findAll();
    }
    
}
