package com.example.jpa.ex01_entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TableGenerator;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity // 이 어노테이션이 붙은 클래스는 JPA가 관리하는 엔티티 클래스가 됨. JPA는 이 클래스를 데이터베이스 테이블과 매핑하여 관리함
@Table(name = "users") // 이 어노테이션은 엔티티 클래스가 매핑될 데이터베이스 테이블의 이름을 지정. 만약 @Table 어노테이션이 생략되면, JPA는 기본적으로 엔티티 클래스의 이름을 테이블 이름으로 사용
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED) // 롬복 어노테이션, 이 어노테이션이 붙은 클래스는 기본 생성자가 자동으로 생성됨. JPA는 엔티티 객체를 데이터베이스에서 조회할 때, 먼저 기본 생성자를 사용하여 객체를 인스턴스화한 후, setter 메서드나 필드 접근을 통해 값을 설정하기 때문에, 기본 생성자가 반드시 필요함
@Getter // 롬복 어노테이션, 이 어노테이션이 붙은 클래스는 모든 필드에 대한 getter 메서드가 자동으로 생성됨. 예를 들어, name 필드에 대한 getName() 메서드가 자동으로 생성되어, 외부에서 User 객체의 name 값을 읽을 수 있게 됨
//왜 @setter는 안쓰는거야? JPA에서는 엔티티 객체의 상태를 변경할 때, setter 메서드를 사용하는 대신, 엔티티 객체의 필드에 직접 접근하여 값을 변경하는 경우가 많습니다. 이는 JPA가 엔티티 객체의 상태를 추적하고 관리하기 위해, 엔티티 객체의 필드에 직접 접근하는 방식을 선호하기 때문입니다. 또한, setter 메서드를 사용하면, 엔티티 객체의 상태 변경이 발생할 때마다, JPA가 해당 변경을 감지하고 처리해야 하기 때문에, 성능 저하가 발생할 수 있습니다. 따라서, JPA에서는 setter 메서드를 사용하지 않고, 엔티티 객체의 필드에 직접 접근하여 값을 변경하는 방식을 권장합니다.
public class User {

  @Id // 이 어노테이션은 해당 필드가 엔티티의 기본 키(primary key)임을 나타냄. JPA는 이 필드를 사용하여 엔티티를 고유하게 식별
  @TableGenerator(name = "userIdGenerator", table = "user_id_seq", pkColumnName = "entity", pkColumnValue = "User", valueColumnName = "nextval", initialValue = 0, allocationSize = 1)

  @GeneratedValue(strategy = GenerationType.TABLE, generator = "userIdGenerator")
  private Long id;

  @Column(nullable = false, length = 100)
  private String username;

  @Column(nullable = false, unique = true, length = 100)
  private String email;

  @CreationTimestamp
  @Column(name = "created_at", nullable = false, updatable = false)
  private LocalDateTime createdAt;


    @Enumerated(EnumType.STRING) // 이 어노테이션은 enum 타입의 필드를 데이터베이스에 저장할 때, 어떻게 저장할지를 지정. 기본적으로는 EnumType.ORDINAL이 사용되어 enum 상수의 순서(0부터 시작)를 저장하지만, EnumType.STRING을 사용하면 enum 상수의 이름을 문자열로 저장할 수 있음
    @Column(length = 5)
  private Role role; // enum 타입의 필드, 이 필드는 데이터베이스에 저장될 때, Role.USER는 "USER"로, Role.ADMIN은 "ADMIN"으로 저장됨
  //Role 클래스에 role이라는 공통변수를 만든다는 건가? 아니면 User 클래스에 role이라는 변수를 만든다는 건가? User 클래스에 role이라는 변수를 만드는 거야. 이 변수는 Role enum 타입으로 선언되어 있어서, User 객체가 가질 수 있는 역할을 나타냄. 예를 들어, User 객체의 role 필드에 Role.USER 값을 할당하면, 해당 사용자는 일반 사용자 역할을 가지게 되고, Role.ADMIN 값을 할당하면 관리자 역할을 가지게 되는 식이야.

  public User(String username, String email, Role role) {
    this.username = username;
    this.email = email;
    this.role = role;
  }
}
