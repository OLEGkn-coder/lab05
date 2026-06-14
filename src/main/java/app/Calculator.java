package app;

public class Calculator {
    public int price(int items, int price){
        return items * price;
    }

    public boolean canBuy(int money, int price){
        return money >= price;
    }

    public String status(int items){
        if(items == 0){
            return "empty";
        }
        if(items < 5){
            return "small";
        }
        return "big";
    }
}