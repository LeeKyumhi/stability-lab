package com.example.stabilitylab.exception;

public class DuplicateEmail extends RuntimeException {
  public DuplicateEmail(String message) {
    super(message);
  }
}
