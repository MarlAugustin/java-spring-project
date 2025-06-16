package com.example.controller;

import java.net.http.HttpResponse;
import java.util.List;
import java.util.NoSuchElementException;

import javax.naming.AuthenticationException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Account;
import com.example.entity.Message;
import com.example.service.AccountService;
import com.example.service.MessageService;

/**
 * TODO: You will need to write your own endpoints and handlers for your controller using Spring. The endpoints you will need can be
 * found in readme.md as well as the test cases. You be required to use the @GET/POST/PUT/DELETE/etc Mapping annotations
 * where applicable as well as the @ResponseBody and @PathVariable annotations. You should
 * refer to prior mini-project labs and lecture materials for guidance on how a controller may be built.
 */
@RestController
public class SocialMediaController {
    private AccountService accountService;
    private MessageService messageService;
    
    SocialMediaController(AccountService accountService, MessageService messageService){
        this.accountService = accountService;
        this.messageService = messageService;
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

    @GetMapping("/accounts/{accountId}/messages")
    public ResponseEntity retrieveAllMessagesFromUser(@PathVariable("accountId") int id)
    {
        try {
            List<Message> messages = messageService.getMessagePostedByUser(id);
            return new ResponseEntity<>(messages,HttpStatus.OK);
        } catch (Exception e) {
            // TODO: handle exception
            return new ResponseEntity<>(HttpStatus.CONFLICT);
        }
    }
    @PostMapping(value ="/messages")
    public ResponseEntity<Message> createMessage(@RequestBody Message message)
    {
       try {
         Account account = accountService.getAccountById(message.getPostedBy());
         if (!account.getUsername().isEmpty())
         {
            if (message.getMessageText().length()<=255 && message.getMessageText().length()>0)
            {
                Message createdMessage = messageService.createMessage(message);
                System.out.println(createdMessage.toString());
                return new ResponseEntity<>(createdMessage, HttpStatus.OK);
            }
         }
       } catch (Exception e) {
        // TODO: handle exception
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
       }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    @GetMapping("/messages")
    public ResponseEntity retrieveAllMessages()
    {
        List<Message> messages = messageService.getAllMessages();
        return new ResponseEntity<>(messages,HttpStatus.OK);
    }
    
    @GetMapping("/messages/{messageId}")
    public ResponseEntity<Message> getMessage(@PathVariable("messageId") int id)
    {
        try {
            Message message = messageService.getMessage(id);
            System.out.println(message.toString());
            return new ResponseEntity<>(message,HttpStatus.OK);
        } catch (Exception e) {
            // TODO: handle exception
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }

    @DeleteMapping("/messages/{messageId}")
    public ResponseEntity<Integer> deleteMessage(@PathVariable("messageId") int id)
    {
        try {
            Message message = messageService.getMessage(id);
            messageService.deleteMessage(message);
            return new ResponseEntity<>(1,HttpStatus.OK);
        } catch (Exception e) {
            // TODO: handle exception
            return new ResponseEntity<>(HttpStatus.OK);
        }
    }

    @PatchMapping("/messages/{messageId}")
    public ResponseEntity<Integer> updateMessage(@PathVariable("messageId") int id, @RequestBody String updatedText)
    {
         try {
            if(updatedText.length()<=255 && updatedText.length()>19)
            {
                Message message = messageService.getMessage(id);
                message.setMessageText(updatedText);
                System.out.println(message.getMessageText());
                messageService.update(message);
                return new ResponseEntity<>(1,HttpStatus.OK);
            }
        } catch (Exception e) {
            // TODO: handle exception
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

    }

}