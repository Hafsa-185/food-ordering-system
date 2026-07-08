package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);

//Customer Info /////////////////////////////////
        Customer customer=new Customer();

        System.out.println("Full Name: ");
        String customerName= input.nextLine();
        customer.setName(customerName);
//        System.out.println(customer.getName());


        System.out.println("Phone: ");
        String customerPhone= input.nextLine();
        customer.setPhone(customerPhone);
//        System.out.println(customer.getPhone());


        System.out.println("E-mail: ");
        String customerEmail= input.nextLine();
        customer.setEmail(customerEmail);
//        System.out.println(customer.getEmail());


        System.out.println("Address: ");
        String customerAddress= input.nextLine();
        customer.setAddress(customerAddress);
//        System.out.println(customer.getAddress());


//MenuItem/////////////////////////////////////////////

        MenuItem menuItem=new MenuItem();

        String itemName= input.nextLine();
        menuItem.setItemName(itemName);



    }
}