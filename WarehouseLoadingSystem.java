
import java.util.ArrayDeque;
import java.util.Scanner;


class Items {
private String code;
private String name;
private String quantity;

public Items(String code, String name, String quantity) {
    this.code = code;
    this.name = name;
    this.quantity = quantity;

}

@Override
public String toString() {
    return code + "|" + name + "|" + quantity;
}

};


class Truck {
private String plate;
private String driver;

public Truck(String plate, String driver) {
    this.plate = plate;
    this.driver = driver;


}

@Override
public String toString() {
    return plate + "|" + driver;
}

}






public class WarehouseLoadingSystem {

      private static ArrayDeque<Items> itemStack = new ArrayDeque<>();
        private static ArrayDeque<Truck> truckQueue = new ArrayDeque<>();
        private static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
      

int choice;

        do { 
        System.out.println("\n === Warehouse Loading System");
        System.out.println("[1] Store item (push)");
        System.out.println("[2] View warehouse stack");
        System.out.println("[3] Register arriving truck (enqueue)");
        System.out.println("[4] View waiting trucks");
        System.out.println("[5] Load next truck (pop item + poll truck)");
        System.out.println("[0] Exit");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> storeItem();
                case 2 -> viewWarehouse();
                case 3 -> registerTruck();
                case 4 -> viewTruck();
                case 5 -> loadNextTruck();
                case 0 -> System.out.println("Exiting the system...");
                default -> System.out.println("Invalid choice, try again.");
            }

        
        } while (choice != 0 );

        
    }

private static void storeItem() {
    System.out.println("\n Enter Item Code: ");
    String code = sc.nextLine();
    System.out.println("Enter Item Name: ");
    String name = sc.nextLine();
    System.out.println("Enter Quantity");
    String quantity = sc.nextLine();

    Items i = new Items(code, name, quantity);
    itemStack.push(i);
    System.out.println("Stored: " + i);




}

private static void viewWarehouse() {
    if (itemStack.isEmpty()) {
        System.out.println("No items stored at the Warehouse");
        return;
    }
    System.out.println("\n TOP -->");
    for (Items i : itemStack) {
        System.out.println(i);
    }
    System.out.println("\n <-- BOTTOM");


}

private static void registerTruck() {

    System.out.println("Enter Truck Plate: ");
    String plate = sc.nextLine();
    System.out.println("Enter Truck Driver: ");
    String driver = sc.nextLine();

    Truck t = new Truck(plate, driver);
    truckQueue.offer(t);
    System.out.println("Stored: " + t);

    
}

private static void viewTruck() {

   if (truckQueue.isEmpty()) {
        System.out.println("No truck waiting at the Warehouse");
        return;
    }
    System.out.println("\n FRONT -->");
    for (Truck t : truckQueue) {
        System.out.println(t);
    }
    System.out.println("\n <-- REAR");



}

private static void loadNextTruck() {
    if (itemStack.isEmpty()) {
        System.out.println("No items available to load");
        return;
    }
    if (truckQueue.isEmpty()) {
        System.out.println("No trucks waiting to laod");
    }

    Items i = itemStack.pop();
    Truck t = truckQueue.poll();
    System.out.println("Loaded: " + i + "->" + t);
    System.out.println("Remaining items: " + itemStack.size());
    System.out.println("Remaining trucks wating: " + truckQueue.size());

    
}





}
