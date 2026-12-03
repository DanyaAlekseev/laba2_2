package service.impl;

import service.NotificationService;

public class SmsNotification implements NotificationService {
    @Override
    public void sendNotification(String message, String recipient) {
        if (!(recipient.startsWith("+7") || recipient.startsWith("8")) || recipient.length() < 11) {
            System.out.println("Предупреждение: некорректный номер телефона [" + recipient + "], SMS не отправлено");
            return;
        }
        System.out.printf("[SMS] На номер [%s] отправлено сообщение: %s%n", recipient, message);
    }
}
