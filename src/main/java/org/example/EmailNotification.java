package org.example;

public class EmailNotification{


    public void send(Customer customer , String msg) {
        System.out.println("Email Send to " + customer.getEmail());
        System.out.println(msg);
    }
}
