package com.example.valid.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.example.valid.dto.MemberCreateRequest;
import com.example.valid.dto.MemberDto;
import com.example.valid.dto.MemberUpdateRequest;
import com.example.valid.exception.CustomException;
import com.example.valid.exception.ErrorCode;

import lombok.Builder;

@Service
public class MemberService {
private final Map<Long, MemberDto> store = new ConcurrentHashMap<>();
private final AtomicLong sequence = new AtomicLong(0);

public MemberService() { //이게 생성자라는데 왜?
save(MemberCreateRequest.builder().username("lee").email("lee@test.com").build());
save(MemberCreateRequest.builder().username("kim").email("kim@test.com").build());
save(MemberCreateRequest.builder().username("sin").email("sin@test.com").build());


}
  

//save

public MemberDto save(MemberCreateRequest request){
  //이메일 중복 검증

  boolean isExistEmail = store.values().stream()
    .anyMatch(member->member.email().equals(request.email()));



  if (isExistEmail) {
    throw new CustomException(ErrorCode.DUPLICATE_EMAIL);
  }


  Long id = sequence.incrementAndGet();
  MemberDto member = MemberDto.builder()
  .id(id)
  .username(request.username())
  .email(request.email())
  .createdAt(LocalDateTime.now())
  .build();

  store.put(id, member);
  return member;
}


// read all 전체조회

public List<MemberDto> findAll() {
  return new ArrayList<>(store.values());
}

// read one 단건조회
public MemberDto findById(Long id) {
  MemberDto foundMember = store.get(id);

  //없는 회원 예외 처리
if (foundMember==null){
  throw new CustomException(ErrorCode.MEMBER_NOT_FOUND);
}

  return foundMember;

}

// update

public MemberDto updateMember(Long id, MemberUpdateRequest request) {
  //회원조회
  MemberDto foundMember = findById(id);
  MemberDto updatedMember = MemberDto.builder() //이거 이해안가
            .id(foundMember.id())
            .username(foundMember.username())
            .email(request.email())
            .createdAt(foundMember.createdAt())
            .build(); //위에도 여기도 왜 빌드로 끝나?
    store.put(id, updatedMember);
    return updatedMember; //리턴값이 왜 마지막에 나옴? 위에 다 변수정의하고 들어갈내용 다 만들었는데..
}


  
// delete
public void deleteById(Long id) {
  findById(id);
    store.remove(id); //store가 db내용 수정하는 쿼리인건가?
  
}

  





}
