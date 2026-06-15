package com.example.mybatis.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.mybatis.domain.Post;
import com.example.mybatis.dto.PageResponse;
import com.example.mybatis.dto.PostCreateRequest;
import com.example.mybatis.dto.PostResponse;
import com.example.mybatis.exception.CustomException;
import com.example.mybatis.exception.ErrorCode;
import com.example.mybatis.mapper.PostMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PostService {

  private final PostMapper postMapper;

  public PostResponse createPost(PostCreateRequest request) {
    Post post = Post.builder()
        .userId(request.userId())
        .title(request.title())
        .content(request.content())
        .build();

    System.out.println("INSERT 이전 Post: " + post);

    // 제약 조건 위배를 대비한 코드 필요
    postMapper.save(post);

    System.out.println("INSERT 이후 Post: " + post);
    // post에는 어떤 정보가 저장되어 있는지?
    // userId + title + content 추가로 INSERT 쿼리 실행 시 MyBatis가 채운 id 값이 함께 존재함

    // post 리턴 시 createdAt 제외한 모든 값 리턴 가능
    // createdAt을 꼭 채워서 리턴하고 싶다면, Post의 id를 이용해 select 한 뒤 그 결과를 반환함
    return findById(post.getId());
  }

  public PostResponse findById(Long id) {
    Post post = postMapper.findById(id)
        .orElseThrow(() -> new CustomException(ErrorCode.POST_NOT_FOUND));
    return PostResponse.from(post);}
    //postMapper.findById(id)에서 Optional로 감싸서 반환하기 때문에, orElseThrow를 이용해 Optional이 비어있을 때 예외를 던지도록 함
    //post로부터 PostResponse 얻기. 객체를 생성하여 반환함

  public PostResponse findById(Long id) {

    public PageResponse<PostResponse> getPosts(int page, int size, String sort) {
        long offset = page * size; //offset이 int가 아닌이유는 페이지네이션에서 offset이 매우 큰 값이 될 수 있기 때문. 예를 들어, page가 1000이고 size가 10이라면 offset은 10000이 됨. 이 경우 int 범위를 초과할 수 있으므로, long 타입을 사용하여 offset을 계산하는 것이 안전함
        long totalElements = postMapper.countAll();
        int totalPages = (int) Math.ceil((double) totalElements / size);
 
        List<Post> posts = postMapper.findAll(offset, size, sort); // postMapper의 findAll 메서드를 호출하여, offset, size, sort를 전달하여 게시글 목록을 조회함. 이 메서드는 MyBatis 매퍼 인터페이스에 정의되어 있으며, XML 매퍼 파일에서 SQL 쿼리와 매핑되어 있음. 반환되는 List<Post>는 조회된 게시글들의 리스트임
        List<PostResponse> postResponses = posts.stream()
                .map(PostResponse::from) // 각 Post 객체를 PostResponse 객체로 변환함. PostResponse 클래스에는 Post 객체를 받아서 필요한 필드만 추출하여 PostResponse 객체를 생성하는 from 메서드가 정의되어 있음
                //post -> postResponse.from(post)와 같은 의미임. PostResponse::from은 메서드 참조로, 각 Post 객체에 대해 PostResponse.from 메서드를 호출하여 PostResponse 객체로 변환함
                //.map(PostResponse::from) 는 파라미터를 처리하는 경우 메서드 참조 문법으로 같은 기능을 수행함. 예를 들어, map(post -> PostResponse.from(post))와 같은 의미임. 메서드 참조는 람다 표현식보다 간결하게 표현할 수 있어서 가독성을 높이는 데 도움이 됨
                .collect(Collectors.toList()); // 변환된 PostResponse 객체들을 리스트로 수집하여 List<PostResponse> 형태로 반환함
 
        return new PageResponse<>(
                postMapper.findAll(offset, size, sort).stream().map(PostResponse::from).collect(Collectors.toList()),
                page,
                size,
                totalElements,
                totalPages
        );
  }
}