package org.example;
import java.util.Scanner;
import java.util.UUID;

import static org.example.Menu.printMenu;


public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);


//Customer Info /////////////////////////////////

        System.out.println("Full Name: ");
        String customerName= input.nextLine();
//        customer.setName(customerName);
//        System.out.println(customer.getName());


        System.out.println("Phone: ");
        String customerPhone= input.nextLine();
//        customer.setPhone(customerPhone);
//        System.out.println(customer.getPhone());


        System.out.println("E-mail: ");
        String customerEmail= input.nextLine();
//        customer.setEmail(customerEmail);
//        System.out.println(customer.getEmail());


        System.out.println("Address: ");
        String customerAddress= input.nextLine();
//        customer.setAddress(customerAddress);
//        System.out.println(customer.getAddress());

        Customer customer=new Customer.CustomerBuilder()
                .name(customerName)
                .address(customerAddress)
                .phone(customerPhone)
                .email(customerEmail)
                .build();


//        UUID newId = UUID.randomUUID();
//        customer.setCustomerID(newId);



//MenuItem/////////////////////////////////////////////


        Menu.printMenu();

        Order order=new Order();
        order.setCustomer(customer);
        while (true){
            System.out.println("To add any of the above items write its name.");
            String itemName= input.nextLine();
            MenuItem menuItem = Menu.searchByItemName(itemName);
            OrderItem orderItem=new OrderItem();
            orderItem.setMenuItem(menuItem);
            order.addOrder(orderItem);

//            System.out.println("If you want to remove item type its name:");
//            String itemNameremoved=input.nextLine();
//            if (itemNameremoved.equals("itemName")) orderItem.removeItem(itemNameremoved);

            System.out.println("If you finished ordering TYPE y Else TYPE n ");
            String ordering=input.nextLine();
            if (ordering.equals("y")) break;
        }


//confirm checkout/////////////////////////////////////////////
        System.out.println("Confirm checkout by typing: confirm ,else TYPE back");
        String confirmation=input.nextLine();

        if (confirmation.equals("confirm")){
            order.checkout(confirmation);

            //PaymentMethod///////////////////////////////////////////////

            System.out.println("Choose appropriate payment method: cash or card or installment");
            String payMethod=input.nextLine();

            PaymentMethod paymentMethod = PaymentMethodFactory.paymentMethodBuilder(payMethod);

            paymentMethod.collectInfo();
            order.setPaymentMethod(paymentMethod);

        }


//print reciept
        order.printReciept();


//confirm payment///////////////////////////////////////////////////



//Notification////////////////////////////////////////////////////
        NotificationService notificationService=new NotificationService();
        notificationService.sendNotification(order);


    }
}