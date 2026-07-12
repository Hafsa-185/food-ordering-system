package org.example;

import java.util.ArrayList;
import java.util.List;

public class Menu {

    public void searchItemByName(){}

    static List<MenuItem> items =new ArrayList<>();

    static {
        MenuItem pasta = new MenuItem("pasta",100);
//        items.add(new MenuItem("pizza",150));
        MenuItem pizza = new MenuItem("pizza",150);
        MenuItem sandwidch = new MenuItem("sandwich",70);

        items.addAll(List.of(pasta,pizza,sandwidch));
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public void setItems(List<MenuItem> items) {
        this.items = items;
    }


    public static MenuItem searchByItemName(String itemName){
        MenuItem  correct=null;
        for (MenuItem item : items ){
            if (itemName.equals(item.getItemName())){
                correct=item;
                break;
            }
        }
        return correct;

    }

    public static void printMenu(){
        items.forEach(item -> System.out.println(item.getItemName()  + item.getPrice()) );
    }



}
