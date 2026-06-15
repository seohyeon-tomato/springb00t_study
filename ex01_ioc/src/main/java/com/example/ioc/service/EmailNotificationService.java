package com.example.ioc.service;

import org.springframework.stereotype.Component;

@Component // new EmailNotificationService()를 대체함. 빈으로 대체한다는 뜻..

public class EmailNotificationService implements NotificationService {
  @Override
  public void sendNotification(String message) {
    System.out.println("[이메일 발송]"+message);
  }
}
