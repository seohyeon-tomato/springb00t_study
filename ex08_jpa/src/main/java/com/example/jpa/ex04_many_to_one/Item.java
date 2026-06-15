package com.example.jpa.ex04_many_to_one;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED )
@Table(name = "items")
@Getter

public class Item {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY) // @Id 어노테이션은 해당 필드가 엔티티의 기본 키임을 나타냅니다. @GeneratedValue(strategy = GenerationType.IDENTITY)는 기본 키의 생성 전략을 지정하는데, 여기서는 데이터베이스에서 자동으로 증가하는 값을 사용하도록 설정합니다. 즉, 새로운 Item이 저장될 때마다 id 값이 자동으로 증가하여 할당됩니다.
  private Long id;

  @Column(nullable = false, length = 100)
  private String itemName;

  // @ManyToOne 어노테이션을 사용하여 Category 엔티티와의 다대일 관계를 설정합니다. fetch = FetchType.LAZY는 지연 로딩을 의미하며, 이는 Item 엔티티가 로드될 때 Category 엔티티가 즉시 로드되지 않고 실제로 필요한 시점에 로드된다는 것을 의미합니다. @JoinColumn(name = "category_id")는 Item 테이블에 category_id라는 외래 키 컬럼이 생성되어 Category 엔티티와의 관계를 맺게 됩니다.

  @ManyToOne(fetch = FetchType.LAZY)// @ManyToOne 어노테이션은 Item 엔티티가 Category 엔티티와 다대일 관계임을 나타냅니다. fetch = FetchType.LAZY는 지연 로딩을 의미하며, 이는 Item 엔티티가 로드될 때 Category 엔티티가 즉시 로드되지 않고 실제로 필요한 시점에 로드된다는 것을 의미합니다. 이렇게 하면 성능이 향상될 수 있습니다.  @ManyToOne(fetch = FetchType.EAGER) = > 페치 안쓴거랑 동일한 기능(디폴트) , 즉 find()호출 시 연관 관계를 가진 테이블을 함께 참조하는 것

  @JoinColumn(name = "category_id", foreignKey = @ForeignKey(name = "fk_item_to_category"))
  // foreignKey 속성을 사용하여 외래 키 제약 조건의 이름을 지정할 수 있습니다. 이렇게 하면 데이터베이스에서 생성되는 외래 키 제약 조건의 이름이 fk_item_category로 설정됩니다. 이는 데이터베이스 스키마를 명확하게 이해하고 관리하는 데 도움이 됩니다.
  private Category category;

  public Item(String itemName, Category category) {
    this.itemName = itemName;
    this.category = category;
  }

  @Override
  public String toString() {
    return "Item [id=" + id + ", itemName=" + itemName + ", category=" + category + "]";
  }
  

}
