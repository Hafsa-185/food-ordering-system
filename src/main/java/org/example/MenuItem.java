package org.example;

public class MenuItem {

    private String itemName;
    private double price;
    private String category;

public MenuItem(String itemName,double price){
    this.itemName=itemName;
    this.price = price;

}


    public void setItemName(String itemName) {
        this.itemName = itemName;
    }
    public String getItemName() {
        return itemName;
    }



    public void setPrice(double price) {
        this.price = price;
    }
    public double getPrice() {
        return price;
    }



    public void setCategory(String category) {
        this.category = category;
    }
    public String getCategory() {
        return category;
    }


}
