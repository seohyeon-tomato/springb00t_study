package com.example.jpa.ex06_bidirection;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Table(name = "orders")
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@ToString

public class Order {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String orderNumber;

  // 양방향 연관관계의 주인이 아니라고 명시: mappedBy
  // mappedBy 속성에는 반대편의 필드명 작성
  @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true) 
  //CascadeType.ALL : 영속성 전이(부모만 영속화해도, 자식이 함께 영속화됨)
  private List<OrderItem> orderItems = new ArrayList<>();

  public Order(String orderNumber) {
    this.orderNumber = orderNumber;
  }

  //비즈니스 메서드
  public void addOrderItem(OrderItem i) {
    this.orderItems.add(i); //order123주문에 ipad를 넣는다.
    if (item.getOrder() != null)
    item.setOrder(this); // ipad의 주문 번호를 order123으로 세팅한다.
  }
//test

}
