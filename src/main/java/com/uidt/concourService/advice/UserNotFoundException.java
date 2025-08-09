package com.uidt.concourService.advice;
import java.lang.RuntimeException;



public class UserNotFoundException  extends RuntimeException{
    public UserNotFoundException(int userId){
        super("User not found with Id: " + userId);
    }

}
