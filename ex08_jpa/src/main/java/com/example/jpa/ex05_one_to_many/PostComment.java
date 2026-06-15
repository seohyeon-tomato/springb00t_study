package com.example.jpa.ex05_one_to_many;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name="post_comments")
@NoArgsConstructor(access = lombok.AccessLevel.PROTECTED)
@Getter

//자식 엔티티

public class PostComment {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)

  private Long id;

  private String content;

  public PostComment(String content) {
    this.content = content;
  }

  @Override
  public String toString() {
    return "PostComment [id=" + id + ", content=" + content + "]";
  }

  
}
