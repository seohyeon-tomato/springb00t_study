package com.example.valid.exception;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

  private final ErrorCode errorCode; 

    public CustomException(ErrorCode errorCode) {
  super(errorCode.getMessage());
  this.errorCode = errorCode; //매개변수(this) 값을 필드(오른쪽)에 저장해라
  }
  

}
