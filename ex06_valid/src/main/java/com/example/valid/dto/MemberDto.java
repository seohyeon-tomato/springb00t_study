package com.example.valid.dto;

import java.time.LocalDateTime;

import lombok.Builder;
@Builder
public record MemberDto(
  Long id, // db랑 소통하는 항목
  String username,// user
  String email,// user 
  LocalDateTime createdAt // db
) {

}
