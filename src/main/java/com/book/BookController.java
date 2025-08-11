package com.book;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class BookController {

 List<Book> b = new ArrayList<>();
	
	public BookController() {
		 
		b.add(new Book(1,"JAVA",800));
		b.add(new Book(2," ADV JAVA",1800));
		b.add(new Book(3,"OOPs",900)); 
		
	}
	
//----------------------------------GET  ALL  THE  BOOKS-------------------------------------------------------------------------------
	@GetMapping("/book")
	public List<Book> getAllbooks(){
		return b;
	}
	
//----------------------------------GET  THE  PARTICULAR  BOOK  BY  ID-----------------------------------------------------------------
	 @GetMapping("/{id}")
	    public Book getBookById(@PathVariable int id) {
		 
	        return b.stream().filter(book -> book.getId() == id).findFirst().orElse(null); 
	        
	    }
	 
//----------------------------------ADD  THE  NEW  BOOK  IN  THE  LIST-----------------------------------------------------------------
	 @PostMapping("/book")
	    public String addBook(@RequestBody Book book) {
	        b.add(book); 
	        return "Book added successfully!";
	    }
	 
//-----------------------------------DELETE  THE  BOOK  FROM  LIST  BY  ID---------------------------------------------------------------------	 
     @DeleteMapping("/{id}")
     public String deletebyid(@PathVariable int id) {
    	 boolean removed = b.removeIf(book -> book.getId() == id);
    	    if (removed) {
    	        return "Book deleted successfully";
    	    } else {
    	        return "Book with id " + id + " not found";
    	    }
     }
     
//----------------------------------UPDATE  THE  DATA  OF  BOOK  IN  THE  LIST-------------------------------------------------------------------------     
	
     @PutMapping("/{id}")
     public Book updatebook(@RequestBody Book book , @PathVariable int id) {
    	 for (int i = 0; i < b.size(); i++) {
    	        if (b.get(i).getId() == id) {
    	            // Update all fields including id
    	            b.get(i).setId(book.getId());
    	            b.get(i).setName(book.getName());
    	            b.get(i).setCost(book.getCost());
    	            return b.get(i);
    	        }
    	    }
    	    return null;
     }
}
 
