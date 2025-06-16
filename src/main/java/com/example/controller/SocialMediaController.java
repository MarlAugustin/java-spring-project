package com.example.controller;

import java.net.http.HttpResponse;
import java.util.NoSuchElementException;

import javax.naming.AuthenticationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Account;
import com.example.service.AccountService;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
@RestController
public class SocialMediaController {
    private AccountService accountService;
    
    SocialMediaController(AccountService accountService){
        this.accountService = accountService;
    }
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody Account account){
        String username = account.getUsername();
        String password = account.getPassword();
        try {
            accountService.accountDoesNotExists(username);
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        } catch (NoSuchElementException e) {
            // THis error occurs when we try to get an account with a username that doesn't exist
            if(username.length()>0 && password.length()>=4)
            {
                Account createdAccount = accountService.registration(username, password);
                String body = createdAccount.toString();
                return new ResponseEntity<>(body, HttpStatus.OK);

            }
        } catch (Exception e){
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        }
        return null;
        
    }
 
    @PostMapping(value = "/login")
    public ResponseEntity<Account> login(@RequestBody Account account){
        String username = account.getUsername();
        String password = account.getPassword();
        // System.out.println(username + " : " +password);
        try {
            Account loggedAccount = accountService.login(username, password);
            // System.out.println(loggedAccount.toString());
            return new ResponseEntity<>(loggedAccount, HttpStatus.OK);

        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }
    }
}