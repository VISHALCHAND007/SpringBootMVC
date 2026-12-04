package com.example.web.springweb.exceptions;

public class DepartmentNotFoundException extends RuntimeException {
   public DepartmentNotFoundException(String message) {
       super(message);
   }
}
