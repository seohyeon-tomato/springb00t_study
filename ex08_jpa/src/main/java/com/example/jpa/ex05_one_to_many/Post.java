package com.example.jpa.ex05_one_to_many;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "posts")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter

public class Post {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @OneToMany(cascade = CascadeType.PERSIST) 
    //cascade=cascadetype.persist : post영속화 시 연관관계를 가진 postcomment를 함께 영속화
    @JoinColumn(name="post_id") // Post(부모)가 아닌 자식테이블에 생성할 fk칼럼명 작성
    private List<PostComment> comments = new ArrayList<>();

    public Post(String title) {
      this.title=title;
    }

    @Override
    public String toString() {
      return "Post [id=" + id + ", title=" + title + ", comments=" + comments + "]";
    }

    //비즈니스 편의 상 만든 메서드
    public void addComment(PostComment c) {
      this.comments.add(c);
    }




}
