package org.example;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Order{

    private Customer customer;
    private List<OrderItem> items =new ArrayList<>();
    private double totalPrice=0;
    private Instant orderTime=Instant.now();
    private PaymentMethod paymentMethod;


    public void setCustomer(Customer customer){
        this.customer=customer;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public void addOrder(OrderItem orderItem){
        this.items.add(orderItem);
        System.out.println(items.size());
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    //payment method


    public String checkout(String confirmation){
        return confirmation;
    }




    public void printReciept(){
        System.out.println("Reciept");

        customer.customerInfoRiciept();

        System.out.println("Items Ordered:");

        System.out.println(orderTime);

        items.forEach(item -> {
            System.out.println(item.getMenuItem().getItemName() + "   " + item.getMenuItem().getPrice());
        }  );

        items.forEach(item -> {
            totalPrice+=item.getMenuItem().getPrice();
        }  );
        System.out.println(totalPrice);

        paymentMethod.getRiciept();

    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public Customer getCustomer() {
        return customer;
    }

    //pay
}



