package com.example.jpa;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SampleTests {

  @Test
  void sampleTest(){
    assertEquals(1, 1);
  }
}
