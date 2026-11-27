
class CoffeeOrder{
    static final String SHOP_NAME = "fruitpick";

    private static int totalOrders;

    private String drinkName;

    CoffeeOrder(String drinkName){
        this.drinkName = drinkName;
        totalOrders += 1;
    }

    void printReceipt(){
        System.out.println("you've ordered: " + drinkName + " from: " + SHOP_NAME);
    }

    static int getTotalOrders(){
        return totalOrders;
    }


}

public class CoffeeShop {
    static void main() {
        CoffeeOrder capuccino = new CoffeeOrder("capuccino");
        CoffeeOrder latte = new CoffeeOrder("latte");

        latte.printReceipt();
        capuccino.printReceipt();

        int totalOrders = CoffeeOrder.getTotalOrders();
        System.out.println(totalOrders);

        System.out.println("shop name: " + CoffeeOrder.SHOP_NAME);



    }

}
