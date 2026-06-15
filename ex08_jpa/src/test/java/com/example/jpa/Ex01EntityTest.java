package com.example.jpa;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.jpa.util.JpaUtil;

import jakarta.persistence.EntityManager;

import static org.junit.jupiter.api.Assertions.assertNotNull;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


import com.example.jpa.ex01_entity.Product;
import com.example.jpa.ex01_entity.Role;
import com.example.jpa.ex01_entity.User;

@SpringBootTest
public class Ex01EntityTest {

  // 엔티티 매니저 (영속성 컨텍스트 관리자)
  private EntityManager em;

  // 테스트 시작 전 엔티티 매니저를 만들기 위해 팩토리(공장)부터 지어둠
  @BeforeAll
  static void setUpBeforeClass() {
    JpaUtil.initFactory();
  }

  // 각 테스트 시작 전 엔티티 매니저를 생성
  @BeforeEach
  void setUp() {
    em = JpaUtil.getEntityManager();
  }

  // 각 테스트 종료 후 엔티티 메니저를 닫아줌
  @AfterEach
  void tearDown() {
    if (em != null && em.isOpen()) {
      em.close();
    }
  }

  // 전체 테스트 종료 후 엔티티 매니저 팩토리를 닫아줌
  @AfterAll
  static void tearDownAfterClass() {
    JpaUtil.closeFactory();
  }

  //이제부터 테스트 진행
  @Test

  @DisplayName("기본 엔티티 저장 및 확인")
  void testEntityMapping() {
    // 새 엔티티 생성(엔티티 매니저가 관리하는 엔티티가 아님. 테스트라서 영속성 컨텍스트 관리 없이 객체 생성)
    Product product = new Product("P001", "샘플 노트북", 100000, "가볍고 높은 성능");

    //엔티티 매니저가 엔티티를 관리함
    //세부 핵심 특징: 관리되는 엔티티는 반드시 ID 값을 가져야 함. ID 값이 없는 엔티티는 영속성 컨텍스트에서 관리되지 않음
    //AUTO_INCREMENT 전략을 사용하는 경우 persist() 메서드를 호출하면 JPA가 자동으로 ID 값을 생성하여 엔티티에 할당합니다. 따라서, persist() 메서드를 호출하기 전에 ID 값을 명시적으로 설정할 필요가 없습니다. persist() 호출 즉시 insert 쿼리를 db로 날려 id를 받아온 뒤 영속성 컨텍스트에 저장한다. persist() 메서드 호출 후에는 엔티티가 영속성 컨텍스트에 저장되고, ID 값이 자동으로 할당됩니다.
    em.persist(product); // 영속성 컨텍스트에 엔티티를 저장, 아직 데이터베이스에 저장된 것은 아님

    //id 확인
    //assertThat(product.getId()).isNotNull(); 
    // persist() 호출 후에는 ID 값이 자동으로 할당되어야 함

    assertNotNull(product.getId(), "persist() 호출 후 ID 값이 자동으로 할당되어야 합니다."); // 왜 getId를 쓰는지? getId() 메서드는 Product 엔티티의 ID 필드에 접근하기 위한 getter 메서드입니다. JPA에서는 엔티티의 ID 필드를 통해 해당 엔티티가 영속성 컨텍스트에서 관리되고 있는지를 확인할 수 있습니다. persist() 메서드를 호출하면 JPA가 자동으로 ID 값을 생성하여 엔티티에 할당하므로, persist() 호출 후에는 getId() 메서드를 통해 ID 값이 null이 아닌지 확인하는 것이 일반적인 테스트 방법입니다. 따라서, assertNotNull(product.getId())를 사용하여 persist() 호출 후 ID 값이 자동으로 할당되었는지 검증하는 것입니다.


  }



  @Test
  @DisplayName("PK의 테이블 생성 전략 확인")

  void entityTest(){
    User user = new User("홍길동", "hong@example.com", Role.ADMIN);
    em.persist(user);
    System.out.println("생성된 User 엔티티의 ID: " + user.getId());
    System.out.println("=========user===========");
    System.out.println(user);
    em.getTransaction().commit(); // insert 쿼리를 db로 날리는 시점임
    //em.getTransaction() 과 tx. 차이는 em.getTransaction()는 EntityManager에서 트랜잭션을 관리하는 방법입니다. EntityManager는 JPA에서 엔티티 객체를 관리하는 핵심 인터페이스로, 데이터베이스와의 상호작용을 담당합니다. em.getTransaction()은 EntityManager에서 현재 트랜잭션을 가져오는 메서드입니다. 이 메서드를 호출하면 현재 트랜잭션이 존재하지 않으면 새로운 트랜잭션이 생성되고, 이미 존재하는 트랜잭션이 있으면 해당 트랜잭션이 반환됩니다. 따라서, em.getTransaction()은 EntityManager에서 트랜잭션을 시작하거나 현재 트랜잭션에 접근할 때 사용되는 메서드입니다.
    //반면에, tx는 일반적으로 트랜잭션 객체를 나타내는 변수명으로 사용됩니다. 예를 들어, EntityTransaction tx = em.getTransaction();와 같이 트랜잭션 객체를 가져와서 tx라는 변수에 할당하는 경우가 많습니다. 이 경우, tx는 EntityTransaction 객체를 참조하는 변수로, 트랜잭션을 시작하거나 커밋하는 등의 작업을 수행할 때 사용됩니다. 따라서, em.getTransaction()은 EntityManager에서 트랜잭션을 가져오는 메서드이고, tx는 해당 트랜잭션 객체를 참조하는 변수입니다.

  }
}
