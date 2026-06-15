package com.example.ioc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;

import com.example.ioc.service.NotificationService;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.web.bind.annotation.RequestMapping;


@Controller
public class UserController {

  //알림 서비스 객체
  /* 1번. 오토와이어 
  @Autowired
  private NotificationService notificationService;

  2번. 세터 (세터의 매개변수로 주입)
  @Autowired
  private NotificationService notificationService;

  public void setNotificationService(NotificationService notificationService) {
    this.notificationService = notificationService;
  }*/

  //3번. constructor (컨스트럭터의 매개변수로 주입)
  //@Autowired: 스프링 4.3이후 생성자가 1개인 경우 생략 가능
  private NotificationService notificationService;
  public UserController(NotificationService notificationService) {
    this.notificationService = notificationService;
  }


  // 실무 DI
  // 객체 NPE 방지 (Null point exception 방지)
  //  private NotificationService notificationService; 선언하면 기본은 null값이고 채우는건 부트가 한다고함. 

  //객체 불변성 유지
  // 순환 참조 방지 ( a->b , b->a 참조 구조 안돼!)

  //그래서 필드 선언시 final 키워드를 추가함

  private final NotificationService notificationService;
  private final ObjectMapper objectMapper;

  public UserController(
    @Qualifier("smsNotification") NotificationService notificationService, ObjectMapper objectMapper) {
      this.notificationService = notificationService;
      this.objectMapper = objectMapper;
    }
  

  //회원가입시 알림 서비스 사용
  @RequestMapping("/join") //http://localhost:8080/join
  public void createUser() {
    notificationService.sendNotification("반갑습니다");
  }

  //회원정보 수정시 알림 서비스 사용
  @RequestMapping("/modify")
  public void modifyUser() {
    notificationService.sendNotification("수정완료");
  }
  }
  

