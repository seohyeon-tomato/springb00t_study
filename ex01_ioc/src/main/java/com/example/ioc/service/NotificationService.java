package com.example.ioc.service;

public interface NotificationService {
  public abstract void sendNotification(String message);
  //인터페이스는 앞에 퍼블릭 앱스트랙 생략가능
}
