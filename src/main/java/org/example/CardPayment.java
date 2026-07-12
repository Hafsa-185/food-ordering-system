package org.example;
import java.util.Scanner;

public class CardPayment implements PaymentMethod{
    Scanner input=new Scanner(System.in);

    private String CardName;
    private String CardNumber;


    public String getCardName() {
        return CardName;
    }

    public void setCardName(String cardName) {
        CardName = cardName;
    }

    public String getCardNumber() {
        return CardNumber;
    }

    public void setCardNumber(String cardNumber) {
        CardNumber = cardNumber;
    }

    @Override
    public void collectInfo() {
        System.out.println("Enter your card name: ");
        String cardName=input.nextLine();
        setCardName(cardName);

        System.out.println("Enter your card number: ");
        String cardNumber=input.nextLine();
        setCardNumber(cardNumber);
    }

    @Override
    public void getRiciept() {
        System.out.println(getCardName() + "   " + getCardNumber());
    }
}
