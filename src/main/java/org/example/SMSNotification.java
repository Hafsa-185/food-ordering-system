package org.example;

public class SMSNotification{

    public void send(Customer customer , String msg) {
        System.out.println("SMS Send to " + customer.getPhone());
        System.out.println(msg);
    }

}
