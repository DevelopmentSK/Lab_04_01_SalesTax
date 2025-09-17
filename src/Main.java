public class Main {
    public static void main(String[] args) {
        double price = 19.99;
        double taxRate = 0.05;
        double salesTax = price * taxRate;
        System.out.printf("Price: $%.2f%n", price);
        System.out.printf("Sales tax at %.2f%% is: $%.2f%n", taxRate * 100, salesTax);
    }
}
