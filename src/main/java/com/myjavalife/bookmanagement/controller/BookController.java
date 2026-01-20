package com.myjavalife.bookmanagement.controller;

import com.myjavalife.bookmanagement.jwt.JwtUtil;
import com.myjavalife.bookmanagement.model.AuthenticationRequest;
import com.myjavalife.bookmanagement.model.AuthenticationResponse;
import com.myjavalife.bookmanagement.model.Book;
import com.myjavalife.bookmanagement.service.BookService;
import com.myjavalife.bookmanagement.springsecurity.MyUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private MyUserDetailsService userDetailsService;
    @Autowired
    private JwtUtil jwtTokenUtil;
    @Autowired
    private BookService bookService;

    

    @PostMapping(value = "/authenticate")
    public ResponseEntity<?>createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest)throws Exception{
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(),authenticationRequest.getPassword()));

        }catch (BadCredentialsException e){
            throw new Exception("incorrect password",e);

        }
        final UserDetails userDetails=userDetailsService.loadUserByUsername(authenticationRequest.getUsername());
        final String jwt=jwtTokenUtil.generateToken(userDetails);
        return ResponseEntity.ok(new AuthenticationResponse(jwt));
    }

    @GetMapping(value = "/books")
    public List<Book> getallbooks(){
        return bookService.getallbooks();
    }
    @PostMapping(value = "/books")
    public String addbook(@RequestBody Book book){
        bookService.addbook(book);
        return "book addes successfully";
    }
    @GetMapping(value = "/books/{book_id}")
    public Book getbook(@PathVariable int book_id){
        return bookService.getbook(book_id);
    }
    @PutMapping(value="/books/{book_id}")
    public String updatebook(@RequestBody Book book,@PathVariable int book_id){
        bookService.updatebook(book,book_id);
        return "book updated";
    }
    @DeleteMapping(value = "/books/{book_id}")
    public String deletebook(@PathVariable int book_id){
        bookService.deletebook(book_id);
        return "book updated";
    }
}
