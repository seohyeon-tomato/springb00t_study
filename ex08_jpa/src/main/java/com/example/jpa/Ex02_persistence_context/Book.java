package com.example.jpa.Ex02_persistence_context;

public class Book {

  private Long id;
  private String title;
  private String author;

  public Book() {
  }

  public Book(Long id, String title, String author) {
    this.id = id;
    this.title = title;
    this.author = author;
  }

  @Override
  public String toString() {
    return "Book [id=" + id + ", title=" + title + ", author=" + author + "]";
  }

  // 책 이름을 바꿔 주는 비즈니스 메서드 (setter 메서드 대신, 비즈니스 메서드를 통해 책 이름을 변경하는 방식은 객체 지향적인 설계
  // 원칙에 부합합니다. 이렇게 하면, 책 이름을 변경할 때 추가적인 로직이나 검증을 쉽게 추가할 수 있습니다.)

}
