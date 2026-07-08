package org.example;

public class Customer {

    private String Name;
    private String Phone;
    private String Email;
    private String Address;
    public String CustomerID;


    public void setName(String name){
        this.Name=name;
    }
    public String getName(){
        return Name;
    }


    public void setPhone(String phone){
        this.Phone=phone;
    }
    public String getPhone(){
        return Phone;
    }


    public void setEmail(String email){
        this.Email=email;
    }
    public String getEmail(){
        return Email;
    }


    public void setAddress(String address){
        this.Address=address;
    }
    public String getAddress(){
        return Address;
    }


}
