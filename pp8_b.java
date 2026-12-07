
class Restaurant {

    double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * 0.10;
        return foodPrice + tax;
    }

    int estimateDeliveryTime() {
        return 40;
    }
}

class FastFoodRestaurant extends Restaurant {

    @Override
    double calculateTotalBill(double foodPrice) {
        double tax = foodPrice * 0.15;
        return foodPrice + tax;
    }

    @Override
    int estimateDeliveryTime() {
        return 20;
    }
}

class FineDiningRestaurant extends Restaurant {

    @Override
    int estimateDeliveryTime() {
        return 60;
    }
}

public class pp8_b {

    public static void main(String[] args) {

        Restaurant r1 = new Restaurant();
        FastFoodRestaurant r2 = new FastFoodRestaurant();
        FineDiningRestaurant r3 = new FineDiningRestaurant();

        double foodPrice = 1000;

        System.out.println("General Restaurant");
        System.out.println("Total Bill: " + r1.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r1.estimateDeliveryTime() + " minutes");

        System.out.println("----------------------");

        System.out.println("Fast Food Restaurant");
        System.out.println("Total Bill: " + r2.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r2.estimateDeliveryTime() + " minutes");

        System.out.println("----------------------");

        System.out.println("Fine Dining Restaurant");
        System.out.println("Total Bill: " + r3.calculateTotalBill(foodPrice));
        System.out.println("Delivery Time: " + r3.estimateDeliveryTime() + " minutes");
    }
}
