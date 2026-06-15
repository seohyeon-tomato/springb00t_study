package com.example.jpa.ex04_many_to_one;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "categories")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED) // JPA는 기본 생성자가 필요하므로 Lombok의 @NoArgsConstructor를 사용하여 기본 생성자를 생성합니다.
@Getter // 값을 바꿀일이 있으면 메서드를 만들어서 하지 세터는 사용 x  

public class Category {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 100)
  private String name;

  public Category(String name) {
    this.name = name;
  }

  @Override
  public String toString() {
    return "Category [id=" + id + ", name=" + name + "]";
  } // toString() 메서드를 오버라이드하여 객체의 문자열 표현을 정의합니다. 이는 디버깅이나 로그 출력 시 유용합니다. 메서드를 오버라이드 한다는건 부모 클래스의 메서드를 자식 클래스에서 재정의하여 사용하는 것을 말합니다. 1:다 관계에서 다 쪽(자식)에서 1 쪽(부모)의 정보를 출력할 때 사용합니다.

}
