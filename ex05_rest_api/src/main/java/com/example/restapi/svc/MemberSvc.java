package com.example.restapi.svc;

import java.util.List;

import com.example.restapi.dto.MemberRequest;
import com.example.restapi.dto.MemberResponse;

public interface MemberSvc {
  MemberResponse save(MemberRequest request);
  List<MemberResponse> findAll();

  MemberResponse findById(Long id);

  MemberResponse update(MemberRequest request, Long id);
  
  void deleteById(Long id);



}
