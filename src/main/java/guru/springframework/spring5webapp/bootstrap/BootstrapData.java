/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package guru.springframework.spring5webapp.bootstrap;

import guru.springframework.spring5webapp.domain.Author;
import guru.springframework.spring5webapp.domain.Book;
import guru.springframework.spring5webapp.domain.Publisher;
import guru.springframework.spring5webapp.repository.AuthorRepository;
import guru.springframework.spring5webapp.repository.BookRepository;
import guru.springframework.spring5webapp.repository.PublisherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 *
 * @author miron.maksymiuk
 */
@Component
public class BootstrapData implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;
    private final PublisherRepository publisherRepository;

    public BootstrapData(AuthorRepository authorRepository, 
            BookRepository bookRepository,
            PublisherRepository publisherRepository) {
        this.authorRepository = authorRepository;
        this.bookRepository = bookRepository;
        this.publisherRepository = publisherRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("hello world");
        
        Book dddBook = new Book();
        dddBook.setTitle("Domain Driven Development");
        dddBook.setIsbn("abc1234");
        
        Book noEjbBook = new Book();
        noEjbBook.setTitle("J2EE Development without EJB");
        noEjbBook.setIsbn("xyz1234");
        
        Author eric = new Author();
        eric.setFirstName("Eric");
        eric.setLastName("Evans");
        
        Author rod = new Author();
        rod.setFirstName("Rod");
        rod.setLastName("Johnson");
        
        Publisher helion = new Publisher();
        helion.setName("Helion");
        helion.setAddress("Śniadeckich 13/4");
        helion.setCity("Koszalin");
        helion.setZip("75-453");
        helion.setState("Zachodniopomorskie");
        
        Author ericSaved = authorRepository.save(eric);
        Author rodSaved = authorRepository.save(rod);
        Book dddSaved = bookRepository.save(dddBook);
        Book noEjbSaved = bookRepository.save(noEjbBook);
        Publisher helionSaved = publisherRepository.save(helion);
        
        ericSaved.getBooks().add(dddSaved);
        rodSaved.getBooks().add(noEjbSaved);        
        noEjbSaved.getAuthors().add(rodSaved);
        dddSaved.getAuthors().add(ericSaved);
        noEjbSaved.setPublisher(helionSaved);
        dddSaved.setPublisher(helionSaved);
        helionSaved.getBooks().add(dddSaved);
        helionSaved.getBooks().add(noEjbSaved);
        
        authorRepository.save(ericSaved);
        authorRepository.save(rodSaved);
        bookRepository.save(noEjbSaved);
        bookRepository.save(dddSaved);
        publisherRepository.save(helionSaved);
        
        System.out.println("Book count: " + bookRepository.count());
        System.out.println("Author count: " + authorRepository.count());
        System.out.println("Publisher count: " + publisherRepository.count());
        System.out.println("Books: " + bookRepository.findAll());
        System.out.println("Authors: " + authorRepository.findAll());
        System.out.println("Publishers: " + publisherRepository.findAll());
    }
    
}
