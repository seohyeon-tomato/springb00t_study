package com.example.ioc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration // spring container에 bean을 등록할 수 있는 메서드를 포함하는 클래스임을 선언
public class AppConfig {

  private final ObjectMapper objectMapper;

  AppConfig(ObjectMapper objectMapper) {
    this.objectMapper = objectMapper;
  }

  //bean으로 등록할 객체를 반환하는 메서드
  @Bean
  ObjectMapper objectMapper() { //빈 타입(objectMapper), 빈 이름(objectMapper)

    return new ObjectMapper();


  }

}
