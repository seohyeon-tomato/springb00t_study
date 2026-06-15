package com.example.mybatis.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.mybatis.dto.PageResponse;
import com.example.mybatis.dto.PostCreateRequest;
import com.example.mybatis.dto.PostResponse;
import com.example.mybatis.service.PostService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@RestController // 이 클래스가 RESTful 웹 서비스의 컨트롤러임을 나타냄. 이 어노테이션은 @Controller와 @ResponseBody를 결합한
                // 것으로, 메서드에서 반환하는 객체가 자동으로 JSON으로 변환되어 HTTP 응답 본문에 포함됨
@RequiredArgsConstructor // Lombok 어노테이션으로, final로 선언된 필드에 대한 생성자를 자동으로 생성해줌. 이를 통해 의존성 주입이 간편해짐
@RequestMapping("/api/posts") // 이 컨트롤러에서 처리하는 모든 요청의 기본 경로를 /api/posts로 설정함. 예를 들어, GET /api/posts/{id}는 이
                              // 컨트롤러에서 처리됨
// @RestController는 이 클래스가 RESTful 웹 서비스의 컨트롤러임을 나타냄. 이 어노테이션은 @Controller와
// @ResponseBody를 결합한 것으로, 메서드에서 반환하는 객체가 자동으로 JSON으로 변환되어 HTTP 응답 본문에 포함됨
// @RequiredArgsConstructor는 Lombok 어노테이션으로, final로 선언된 필드에 대한 생성자를 자동으로 생성해줌.
// 이를 통해 의존성 주입이 간편해짐
// @RequestMapping("/api/posts")는 이 컨트롤러에서 처리하는 모든 요청의 기본 경로를 /api/posts로 설정함.
// 예를 들어, GET /api/posts/{id}는 이 컨트롤러에서 처리됨

public class PostController {

    private final PostService postService; // PostService는 게시글과 관련된 비즈니스 로직을 처리하는 서비스 클래스임. 이 필드는 final로 선언되어 있으며,
                                           // @RequiredArgsConstructor 어노테이션에 의해 생성자가 자동으로 생성되어 의존성 주입이 이루어짐
    // PostController는 PostService를 통해 클라이언트의 요청을 처리하고, 적절한 HTTP 응답을 반환하는 역할을 담당함.
    // 예를 들어, 게시글 생성, 조회, 수정, 삭제 등의 요청을 처리할 수 있음

    @PostMapping // HTTP POST 요청을 처리하는 메서드임. 클라이언트가 /api/posts 경로로 POST 요청을 보내면 이 메서드가 호출됨
    public ResponseEntity<PostResponse> createPost(@Valid @RequestBody PostCreateRequest request) {
        PostResponse postResponse = postService.createPost(request);// PostService의 createPost 메서드를 호출하여 게시글을 생성하고, 그 결과로 PostResponse 객체를 반환받음. PostCreateRequest는 클라이언트로부터 전달받은 게시글 생성 요청 데이터를 담는 DTO 클래스임
        // 예외가 발생할 수 있는 상황: 입력값이 유효하지 않은 경우, 데이터베이스에 문제가 있는 경우 등. 이러한 예외는 PostService에서
        // 처리되며, 적절한 HTTP 상태 코드와 메시지를 포함한 응답이 반환됨
        // 왜 예외가 발생할 수 있는가? 예외는 다양한 이유로 발생할 수 있음. 예를 들어, 클라이언트가 유효하지 않은 데이터를 전송한 경우,
        // 데이터베이스 연결에 문제가 있는 경우, 서버 내부에서 예상치 못한 오류가 발생한 경우 등이 있음. 이러한 예외는 PostService에서
        // 처리되어야 하며, 적절한 HTTP 상태 코드와 메시지를 포함한 응답이 반환되어야 함
        // findById 메서드에서 예외가 발생할 수 있는 상황: 게시글이 존재하지 않는 경우, 데이터베이스에 문제가 있는 경우 등. 이러한 예외는
        // PostService에서 처리되며, 적절한 HTTP 상태 코드와 메시지를 포함한 응답이 반환됨
        // @Valid 어노테이션은 PostCreateRequest 객체의 필드에 대한 유효성 검사를 수행함. 예를 들어, @NotNull,
        // @Size 등의 제약 조건이 PostCreateRequest 클래스의 필드에 적용되어 있다면, 클라이언트가 유효하지 않은 데이터를 전송할
        // 경우 자동으로 예외가 발생하고, 적절한 HTTP 상태 코드와 메시지를 포함한 응답이 반환됨
        return ResponseEntity.status(HttpStatus.CREATED).body(postResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostResponse> getPost(@PathVariable("id") Long id) {
        PostResponse postResponse = postService.findById(id);
        return ResponseEntity.ok(postResponse);
    }

    @GetMapping("/api/posts")
    public ResponseEntity<PageResponse<PostResponse>>  // 페이지네이션을 적용한 게시글 목록 조회 메서드. 클라이언트가 /api/posts 경로로 GET 요청을 보내면 이 메서드가 호출됨
    //왜 <PageResponse<Post>>가 아닌가요? PageResponse는 제네릭 타입으로, 페이지 응답에서 반환되는 콘텐츠의 타입을 유연하게 지정할 수 있도록 함. 여기서는 PostResponse를 제네릭 타입으로 사용하여, 페이지 응답에서 반환되는 콘텐츠가 PostResponse 객체임을 나타냄. 만약 <PageResponse<Post>>로 작성한다면, 페이지 응답에서 반환되는 콘텐츠가 Post 객체임을 나타내게 되며, 이는 클라이언트에게 불필요한 정보를 포함할 수 있음. 따라서 <PageResponse<PostResponse>>로 작성하여, 페이지 응답에서 반환되는 콘텐츠가 PostResponse 객체임을 명확히 하는 것이 좋음
     getPosts(
            @RequestParam(defaultValue = "0", value = "page") int page, //왜 자동입력시 value="page"가 없었나요? @RequestParam 어노테이션에서 value 속성은 클라이언트가 요청할 때 사용하는 쿼리 파라미터의 이름을 지정하는 데 사용됨. 예를 들어, 클라이언트가 /api/posts?page=1&size=10과 같이 요청할 때, value="page"는 page라는 쿼리 파라미터의 값을 int page 변수에 매핑하는 역할을 함. 만약 value="page"가 없으면, Spring은 기본적으로 변수 이름과 동일한 쿼리 파라미터를 찾으려고 시도함. 따라서 @RequestParam(defaultValue = "0") int page로 작성하면, Spring은 page라는 쿼리 파라미터를 찾아서 int page 변수에 매핑하려고 시도할 것이며, 이는 정상적으로 작동할 수 있음. 그러나 명시적으로 value="page"를 지정하는 것은 코드의 가독성을 높이고, 어떤 쿼리 파라미터가 매핑되는지 명확하게 하는 데 도움이 됨
            @RequestParam(defaultValue = "10", value = "size") int size,
            @RequestParam(value="sort", defaultValue = "DESC") String sort) // 이미 DESC를 xml파일에서 설정한 바 있는데 왜 여기서 또 하는지? sort는 클라이언트가 게시글 목록을 정렬하는 방식(예: 오름차순, 내림차순)을 지정하는 데 사용되는 쿼리 파라미터임. 클라이언트가 /api/posts?sort=ASC와 같이 요청할 때, value="sort"는 sort라는 쿼리 파라미터의 값을 String sort 변수에 매핑하는 역할을 함. defaultValue = "DESC"는 클라이언트가 sort 쿼리 파라미터를 제공하지 않을 경우 기본적으로 DESC로 정렬하도록 설정하는 것임. XML 파일에서 이미 DESC로 설정되어 있더라도, 클라이언트가 sort 쿼리 파라미터를 통해 다른 정렬 방식을 지정할 수 있도록 허용하기 위해 이 부분이 필요함. 따라서 클라이언트가 원하는 정렬 방식을 선택할 수 있도록 하기 위해 @RequestParam(value="sort", defaultValue = "DESC") String sort를 추가하는 것이 좋음 


            postService.getPosts(page, size, sort);// PostService의 getPosts 메서드를 호출하여 페이지네이션이 적용된 게시글 목록을 조회하고, 그 결과로 PageResponse<PostResponse> 객체를 반환받음. 클라이언트가 page, size, sort 쿼리 파라미터를 통해 원하는 페이지 번호, 페이지 크기, 정렬 방식을 지정할 수 있도록 함
     return ResponseEntity.ok(pageResponse); 


            PageResponse<PostResponse> pageResponse = postService.getPosts(page, size, sort);
            return ResponseEntity.ok(pageResponse);
        } //
    
