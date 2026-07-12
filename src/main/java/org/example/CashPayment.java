package org.example;

public class CashPayment implements PaymentMethod{

    @Override
    public void collectInfo() {}

    @Override
    public void getRiciept() {
        System.out.println("Cash on delivery");
    }
}
