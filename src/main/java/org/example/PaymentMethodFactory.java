package org.example;

public class PaymentMethodFactory {
    public static PaymentMethod paymentMethodBuilder(String payMethod) {
        if(payMethod.equals("cash")) return new CashPayment();
        else if(payMethod.equals("card")) return new CardPayment();
        else if (payMethod.equals("installment")) return new InstallmentByValuePayment();

        return new CashPayment();
    }
}
