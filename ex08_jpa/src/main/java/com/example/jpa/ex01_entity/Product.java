package com.example.jpa.ex01_entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "products", uniqueConstraints = {
    @UniqueConstraint(name = "UC_PRODUCT_CODE", columnNames = { "product_code" })
})

public class Product {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(name = "product_code", nullable = false, length = 20)
  private String productCode;

  @Column(name = "product_name", nullable = false, length = 100)
  private String name;

  @Column(name = "product_price", nullable = false)
  private int price;

  @Column(name = "registered_at", updatable = false)
  private LocalDateTime registeredAt;

  @Lob
  private String description;

  @Transient
  private String tempSessionId; // 이 필드는 데이터베이스에 저장되지 않음, 즉 영속성 컨텍스트에서 관리되지 않음

  // jpa는 기본 생성자가 반드시 필요하다. (public 또는 protected, public 권한 축소해서 protected 권한 사용
  // 권장
  protected Product() {
  }

  public Product(String productCode, String name, int price, String description) {
    this.productCode = productCode;
    this.name = name;
    this.price = price;
    this.description = description;
    // 위 내용이 왜 자동으로 입력되는지 궁금하다면, JPA의 엔티티 매니저가 객체를 생성할 때, 기본 생성자를 사용하여 객체를 인스턴스화한 후,
    // setter 메서드나 필드 접근을 통해 값을 설정하기 때문입니다.
    // 그게 무슨말이야? JPA는 엔티티 객체를 데이터베이스에서 조회할 때, 먼저 기본 생성자를 사용하여 객체를 생성한 다음, 데이터베이스에서
    // 가져온 값을 해당 객체의 필드에 설정합니다. 이 과정에서 setter 메서드나 필드 접근을 통해 값을 설정하는데, 이때 기본 생성자가
    // 필요합니다. 만약 기본 생성자가 없다면, JPA는 객체를 인스턴스화할 수 없기 때문에 오류가 발생하게 됩니다
    this.registeredAt = LocalDateTime.now(); // 변수 지정 안했는데 왜 자동으로 입력되는지 궁금하다면, 이 부분은 생성자에서 registeredAt 필드에 현재 날짜와 시간을
                                             // 할당하는 코드입니다. 즉, Product 객체가 생성될 때마다 registeredAt 필드에는 자동으로 현재 날짜와 시간이
                                             // 저장됩니다. 따라서, 별도로 값을 지정하지 않아도 registeredAt 필드에는 생성 시점의 날짜와 시간이 자동으로 입력됩니다.

    // JPA 엔티티 설계시 @ToString 사용을 권장하지 않는 이유는, 엔티티 객체가 서로 참조하는 경우, @ToString이 무한 루프에
    // 빠질 수 있기 때문입니다. 예를 들어, Product 엔티티가 Category 엔티티를 참조하고, Category 엔티티가 다시
    // Product 엔티티를 참조하는 경우, @ToString이 서로를 참조하면서 무한 루프에 빠질 수 있습니다. 따라서, JPA 엔티티에서는
    // @ToString 대신 필요한 필드만을 포함하는 별도의 DTO(Data Transfer Object)를 사용하는 것이 좋습니다.

  }

  public Long getId() {
    return id;
  }

  public String getProductCode() {
    return productCode;
  }

  public String getName() {
    return name;
  }

  public int getPrice() {
    return price;
  }

  public LocalDateTime getRegisteredAt() {
    return registeredAt;
  }

  public String getDescription() {
    return description;
  }

  public String getTempSessionId() {
    return tempSessionId;
  }

}
