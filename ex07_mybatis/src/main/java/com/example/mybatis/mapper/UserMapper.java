package com.example.mybatis.mapper;

import org.apache.ibatis.annotations.Mapper;

@Mapper //나는 xml mapper를 호출할때 사용하는 인터페이스
public interface UserMapper {
  long countAll(); // xml mapper에서 id="countAll"인 쿼리 실행하기,
                   //쿼리 실행결과 반환타입이 long
}
