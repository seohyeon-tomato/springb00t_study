package com.example.mybatis.dto

import java.util.List;

public record PageResponse<T>( // 제네릭 타입 T를 사용하여, 페이지 응답에서 반환되는 콘텐츠의 타입을 유연하게 지정할 수 있도록 함
  
    List<T> contents, // 페이지에 포함된 콘텐츠 리스트를 나타냄. 제네릭 타입 T로 지정되어 있어, 다양한 타입의 콘텐츠를 담을 수 있음
    int page,
    int size,
    long totalElements,
    int totalPages) {
}