package com.example.icar.models.exceptions;

public class UnvalidAuthenticationCode extends RuntimeException {
  public UnvalidAuthenticationCode(String message) {
    super(message);
  }
}
