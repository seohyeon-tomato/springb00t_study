package com.example.restapi.svc;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.example.restapi.dto.MemberRequest;
import com.example.restapi.dto.MemberResponse;

@Service
public class MemberSvcimpl implements MemberSvc {

  //인 메모리 데이터베이스
  private final Map<Long, MemberResponse> members = new ConcurrentHashMap<>();



  @Override
  public void deleteById(Long id) {
    // TODO Auto-generated method stub
    
  }

  @Override
  public List<MemberResponse> findAll() {
    // TODO Auto-generated method stub
    return new ArrayList<>();
  }

  @Override
  public MemberResponse findById(Long id) {
    // TODO Auto-generated method stub
    MemberResponse response = members.get(id);
    if (response == null) {
      throw new RuntimeException("존재하지 않는 회원 id:"+id);
    }
    
    return response;
  }

  @Override
  public MemberResponse save(MemberRequest request) {
    
    return null;
  }

  @Override
  public MemberResponse update(MemberRequest request, Long id) {

    //조회 먼저
    MemberResponse foundMember = findById(id);
    // 수정정보를 가진 MemberResponse 새로 생성 후 Map에 저장

    MemberResponse updatedMember = MemberResponse.builder()
    .id(id)
    .email(request.email()) //getemail로 안써도됨 -왜? 레코드라서
    .createdAt((foundMember.createdAt()))
    .build();
    members.put(id, updatedMember);
    return updatedMember;
  }

  @Override
  public void deleteById(Long id);
  return null;
  

}
