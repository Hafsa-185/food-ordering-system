package org.example;

public class NotificationService {
    public void sendNotification(Order order) {
        String msg="Order has been placed successfully with total price: "+order.getTotalPrice();
        SMSNotification smsNotification=new SMSNotification();
        smsNotification.send(order.getCustomer(),msg);
        EmailNotification emailNotification=new EmailNotification();
        emailNotification.send(order.getCustomer(), msg);
    }


}
