package org.example;
import java.util.UUID;

public class Customer {

    private String name;
    private String phone;
    private String email;
    private String address;
    private UUID customerID;


    public void setName(String name){
        this.name=name;
    }
    public String getName(){
        return name;
    }


    public void setPhone(String phone){
        this.phone=phone;
    }
    public String getPhone(){
        return phone;
    }


    public void setEmail(String email){
        this.email=email;
    }
    public String getEmail(){
        return email;
    }


    public void setAddress(String address){
        this.address=address;
    }
    public String getAddress(){
        return address;
    }


    public UUID getCustomerID() {
        return customerID;
    }

    public void setCustomerID(UUID customerID) {
        this.customerID = customerID;
    }

    Customer(){
        this.customerID=UUID.randomUUID();
        UUID newId = UUID.randomUUID();
        setCustomerID(newId);
    }

    public void customerInfoRiciept(){
        System.out.println(getCustomerID());
        System.out.println(getName());
        System.out.println(getPhone());
        System.out.println(getAddress());
        System.out.println(getEmail());
    }




    static class CustomerBuilder{
        private String name;
        private String phone;
        private String email;
        private String address;

        public CustomerBuilder name(String name) {
            this.name = name;
            return this;
        }
        public CustomerBuilder phone(String phone) {
            this.phone = phone;
            return this;
        }
        public CustomerBuilder email(String email) {
            this.email = email;
            return this;
        }
        public CustomerBuilder address(String address) {
            this.address = address;
            return this;
        }


        public Customer build(){
            Customer customer=new Customer();
            customer.setName(name);
            customer.setPhone(phone);
            customer.setEmail(email);
            customer.setAddress(address);
            return customer;
        }

    }

}
