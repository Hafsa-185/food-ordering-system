package org.example;

public class MenuItem {

    private int ItemID;
    private String ItemName;
    private int Price;
    private String Category;


    public void setItemID(int itemID){
        this.ItemID=itemID;
    }

    public int getItemID() {
        return ItemID;
    }



    public void setItemName(String itemName) {
        this.ItemName = itemName;
    }
    public String getItemName() {
        return ItemName;
    }



    public void setPrice(int price) {
        this.Price = price;
    }
    public int getPrice() {
        return Price;
    }



    public void setCategory(String category) {
        this.Category = category;
    }
    public String getCategory() {
        return Category;
    }


}
