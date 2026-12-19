
import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static LinkedHashMap<Integer, FoodItem> menu = new LinkedHashMap<>();
    static LinkedHashMap<Integer, Integer> cart = new LinkedHashMap<>();
    static ArrayList<Order> orderHistory = new ArrayList<>();

    static int orderCounter = 1001;

    static final double DELIVERY_CHARGE = 40.0;

    public static void main(String[] args) {

        addFoodItems();

        System.out.println("========================================");
        System.out.println("       ONLINE FOOD DELIVERY SYSTEM");
        System.out.println("========================================");

        System.out.print("Enter your name: ");
        String customerName = readText();

        System.out.print("Enter mobile number: ");
        String phone = readText();

        System.out.print("Enter delivery address: ");
        String address = readText();

        int choice;

        do {
            System.out.println("\n============== MAIN MENU ==============");
            System.out.println("1. View Food Menu");
            System.out.println("2. Search Food");
            System.out.println("3. Add Food to Cart");
            System.out.println("4. View Shopping Cart");
            System.out.println("5. Update Cart Quantity");
            System.out.println("6. Remove Food from Cart");
            System.out.println("7. Place Order");
            System.out.println("8. View Order History");
            System.out.println("9. Exit");
            System.out.println("=======================================");

            choice = readInt("Enter your choice: ");

            switch (choice) {

                case 1:
                    displayMenu();
                    break;

                case 2:
                    searchFood();
                    break;

                case 3:
                    addToCart();
                    break;

                case 4:
                    viewCart();
                    break;

                case 5:
                    updateCart();
                    break;

                case 6:
                    removeFromCart();
                    break;

                case 7:
                    placeOrder(customerName, phone, address);
                    break;

                case 8:
                    viewOrderHistory();
                    break;

                case 9:
                    System.out.println("\nThank you for using our app!");
                    System.out.println("Have a delicious day!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 9);

        sc.close();
    }

    static void addFoodItems() {

        menu.put(1, new FoodItem(1, "Margherita Pizza", 199, "Pizza"));
        menu.put(2, new FoodItem(2, "Farmhouse Pizza", 299, "Pizza"));
        menu.put(3, new FoodItem(3, "Cheese Burger", 149, "Burger"));
        menu.put(4, new FoodItem(4, "Veg Burger", 99, "Burger"));
        menu.put(5, new FoodItem(5, "White Sauce Pasta", 179, "Pasta"));
        menu.put(6, new FoodItem(6, "Red Sauce Pasta", 169, "Pasta"));
        menu.put(7, new FoodItem(7, "Veg Sandwich", 89, "Sandwich"));
        menu.put(8, new FoodItem(8, "French Fries", 99, "Snacks"));
        menu.put(9, new FoodItem(9, "Cold Coffee", 119, "Drinks"));
        menu.put(10, new FoodItem(10, "Chocolate Shake", 149, "Drinks"));
        menu.put(11, new FoodItem(11, "Paneer Roll", 129, "Rolls"));
        menu.put(12, new FoodItem(12, "Veg Momos", 109, "Snacks"));
    }

    static void displayMenu() {

        System.out.println("\n================ FOOD MENU ================");
        System.out.printf("%-5s %-25s %-15s %-10s%n",
                "ID", "FOOD NAME", "CATEGORY", "PRICE");

        System.out.println("-------------------------------------------");

        for (FoodItem food : menu.values()) {
            System.out.printf("%-5d %-25s %-15s Rs.%-10.2f%n",
                    food.id, food.name, food.category, food.price);
        }

        System.out.println("===========================================");
    }

    static void searchFood() {

        System.out.print("Enter food name or category: ");
        String search = readText().toLowerCase();

        boolean found = false;

        System.out.println("\nSearch Results:");

        for (FoodItem food : menu.values()) {

            if (food.name.toLowerCase().contains(search)
                    || food.category.toLowerCase().contains(search)) {

                food.displayFood();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching food item found.");
        }
    }

    static void addToCart() {

        displayMenu();

        int id = readInt("\nEnter food ID: ");

        if (!menu.containsKey(id)) {
            System.out.println("Invalid food ID!");
            return;
        }

        int quantity = readInt("Enter quantity: ");

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        cart.put(id, cart.getOrDefault(id, 0) + quantity);

        System.out.println(menu.get(id).name + " added to cart successfully!");
    }

    static void viewCart() {

        if (cart.isEmpty()) {
            System.out.println("\nYour shopping cart is empty!");
            return;
        }

        double total = 0;

        System.out.println("\n================ YOUR CART ================");
        System.out.printf("%-22s %-10s %-12s %-12s%n",
                "FOOD ITEM", "QUANTITY", "PRICE", "SUBTOTAL");

        System.out.println("-------------------------------------------");

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            FoodItem food = menu.get(entry.getKey());
            int quantity = entry.getValue();

            double subtotal = food.price * quantity;
            total += subtotal;

            System.out.printf("%-22s %-10d Rs.%-9.2f Rs.%-10.2f%n",
                    food.name, quantity, food.price, subtotal);
        }

        System.out.println("-------------------------------------------");
        System.out.printf("Total Food Amount: Rs.%.2f%n", total);
        System.out.println("===========================================");
    }

    static void updateCart() {

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        viewCart();

        int id = readInt("\nEnter food ID to update: ");

        if (!cart.containsKey(id)) {
            System.out.println("Item not found in cart!");
            return;
        }

        int quantity = readInt("Enter new quantity (0 to remove): ");

        if (quantity < 0) {
            System.out.println("Invalid quantity!");
            return;
        }

        if (quantity == 0) {
            cart.remove(id);
            System.out.println("Item removed from cart.");
        } else {
            cart.put(id, quantity);
            System.out.println("Cart updated successfully!");
        }
    }

    static void removeFromCart() {

        if (cart.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        viewCart();

        int id = readInt("\nEnter food ID to remove: ");

        if (cart.containsKey(id)) {
            cart.remove(id);
            System.out.println("Food item removed successfully!");
        } else {
            System.out.println("Item not found in cart!");
        }
    }

    static void placeOrder(String name, String phone, String address) {

        if (cart.isEmpty()) {
            System.out.println("Please add food to your cart first!");
            return;
        }

        viewCart();

        System.out.println("\n========== CUSTOMER MEMBERSHIP ==========");
        System.out.println("1. Regular Customer");
        System.out.println("2. Premium Customer (20% Discount)");

        int type = readInt("Select membership: ");

        if (type != 1 && type != 2) {
            System.out.println("Invalid membership type!");
            return;
        }

        double foodTotal = calculateTotal();

        Order order;

        if (type == 1) {
            order = new RegularOrder(
                    orderCounter, name, phone, address,
                    foodTotal, DELIVERY_CHARGE, cart, menu
            );
        } else {
            order = new PremiumOrder(
                    orderCounter, name, phone, address,
                    foodTotal, DELIVERY_CHARGE, cart, menu
            );
        }

        System.out.println("\n========== ORDER CONFIRMATION ==========");
        System.out.println("1. Confirm Order");
        System.out.println("2. Cancel Order");

        int confirm = readInt("Enter choice: ");

        if (confirm != 1) {
            System.out.println("Order cancelled.");
            return;
        }

        orderHistory.add(order);

        order.displayBill();

        orderCounter++;

        cart.clear();

        System.out.println("\nYour order has been placed successfully!");
        System.out.println("Thank you for ordering with us!");
    }

    static double calculateTotal() {

        double total = 0;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            FoodItem food = menu.get(entry.getKey());

            total += food.price * entry.getValue();
        }

        return total;
    }

    static void viewOrderHistory() {

        if (orderHistory.isEmpty()) {
            System.out.println("\nNo orders placed yet!");
            return;
        }

        System.out.println("\n============== ORDER HISTORY ==============");

        for (Order order : orderHistory) {

            System.out.println("\nOrder ID: " + order.orderId);
            System.out.println("Customer: " + order.customerName);
            System.out.println("Membership: " + order.membership);
            System.out.printf("Total Amount: Rs.%.2f%n", order.calculateBill());
            System.out.println("-------------------------------------------");
        }
    }

    static int readInt(String message) {

        while (true) {

            System.out.print(message);

            try {
                int number = Integer.parseInt(sc.nextLine().trim());
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    static String readText() {

        while (true) {

            String value = sc.nextLine().trim();

            if (!value.isEmpty()) {
                return value;
            }

            System.out.print("Input cannot be empty. Enter again: ");
        }
    }
}

// FOOD ITEM CLASS

class FoodItem {

    int id;
    String name;
    double price;
    String category;

    FoodItem(int id, String name, double price, String category) {

        this.id = id;
        this.name = name;
        this.price = price;
        this.category = category;
    }

    void displayFood() {

        System.out.printf("%d. %-25s Rs.%.2f (%s)%n",
                id, name, price, category);
    }
}

// ABSTRACT ORDER CLASS

abstract class Order {

    int orderId;
    String customerName;
    String phone;
    String address;
    String membership;

    double foodAmount;
    double deliveryCharge;
    double discount;

    ArrayList<String> orderedItems = new ArrayList<>();

    Order(int orderId, String customerName, String phone,
          String address, double foodAmount,
          double deliveryCharge, String membership,
          Map<Integer, Integer> cart,
          Map<Integer, FoodItem> menu) {

        this.orderId = orderId;
        this.customerName = customerName;
        this.phone = phone;
        this.address = address;
        this.foodAmount = foodAmount;
        this.deliveryCharge = deliveryCharge;
        this.membership = membership;

        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {

            FoodItem food = menu.get(entry.getKey());

            orderedItems.add(
                    food.name + " x " + entry.getValue()
                            + " = Rs." + String.format("%.2f",
                            food.price * entry.getValue())
            );
        }
    }

    abstract double calculateBill();

    void displayBill() {

        System.out.println("\n==========================================");
        System.out.println("             FINAL ORDER BILL");
        System.out.println("==========================================");

        System.out.println("Order ID: " + orderId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Mobile Number: " + phone);
        System.out.println("Delivery Address: " + address);
        System.out.println("Membership: " + membership);

        System.out.println("------------------------------------------");
        System.out.println("ORDERED ITEMS");

        for (String item : orderedItems) {
            System.out.println(item);
        }

        System.out.println("------------------------------------------");

        System.out.printf("Food Amount: Rs.%.2f%n", foodAmount);
        System.out.printf("Discount: Rs.%.2f%n", discount);
        System.out.printf("Delivery Charge: Rs.%.2f%n", deliveryCharge);

        System.out.println("------------------------------------------");

        System.out.printf("FINAL BILL: Rs.%.2f%n", calculateBill());

        System.out.println("==========================================");
    }
}

// REGULAR CUSTOMER ORDER

class RegularOrder extends Order {

    RegularOrder(int orderId, String customerName, String phone,
                 String address, double foodAmount,
                 double deliveryCharge,
                 Map<Integer, Integer> cart,
                 Map<Integer, FoodItem> menu) {

        super(orderId, customerName, phone, address,
                foodAmount, deliveryCharge, "Regular",
                cart, menu);
    }

    @Override
    double calculateBill() {

        discount = 0;

        return foodAmount + deliveryCharge;
    }
}

// PREMIUM CUSTOMER ORDER

class PremiumOrder extends Order {

    PremiumOrder(int orderId, String customerName, String phone,
                 String address, double foodAmount,
                 double deliveryCharge,
                 Map<Integer, Integer> cart,
                 Map<Integer, FoodItem> menu) {

        super(orderId, customerName, phone, address,
                foodAmount, deliveryCharge, "Premium",
                cart, menu);
    }

    @Override
    double calculateBill() {

        discount = foodAmount * 0.20;

        return foodAmount - discount + deliveryCharge;
    }
}
