public class Demo03 {
    static void printCost(Shipment s) {
        System.out.println(s.cost());
    }
    public static void main(String[] args) { // violation of Liskov Substitution Principle like a super class should be replaceable with its subtypes
        printCost(new Standard(2.0));
        printCost(new Express(2.0));
        printCost(new Overnight(2.0));
    }
}
