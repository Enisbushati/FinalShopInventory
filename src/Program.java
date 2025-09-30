import java.util.ArrayList;
import java.util.Scanner;

public class Program {
    private static ArrayList<Food> foods = new ArrayList<>();
    private static ArrayList<Clothes> clothes = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n--- Shop Inventory Menu ---");
            System.out.println("1. Add Food");
            System.out.println("2. Add Clothes");
            System.out.println("3. Show Food Inventory");
            System.out.println("4. Show Clothes Inventory");
            System.out.println("5. Exit");

            int choice = readIntMenu();

            switch (choice) {
                case 1 -> addFood();
                case 2 -> addClothes();
                case 3 -> showFoods();
                case 4 -> showClothes();
                case 5 -> {
                    running = false;
                    System.out.println("\nExiting program...");
                }
                default -> System.out.println("\nInvalid choice! Try again.");
            }
        }

        sc.close();
    }

    private static void addFood() {
        System.out.print("Enter food name: ");
        String name = readNonEmptyString();
        System.out.print("Enter price (e.g. 12.50): ");
        double price = readDouble();
        System.out.print("Enter expiration date (YYYY-MM-DD): ");
        String expiration = readDate();
        foods.add(new Food(name, price, expiration));
        System.out.println("\nFood added successfully!");
    }

    private static void addClothes() {
        System.out.print("Enter clothes name: ");
        String name = readNonEmptyString();
        System.out.print("Enter price (e.g. 99.90): ");
        double price = readDouble();
        System.out.print("Enter size (64–110): ");
        int size = readIntInRange(64, 110);
        clothes.add(new Clothes(name, price, size));
        System.out.println("\nClothes added successfully!");
    }

    private static void showFoods() {
        if (foods.isEmpty()) {
            System.out.println("Food inventory is empty.");
            return;
        }

        for (int i = 0; i < foods.size() - 1; i++) {
            for (int j = 0; j < foods.size() - i - 1; j++) {
                if (foods.get(j).getExpirationDate()
                        .compareTo(foods.get(j + 1).getExpirationDate()) > 0) {
                    Food temp = foods.get(j);
                    foods.set(j, foods.get(j + 1));
                    foods.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n--- Food Inventory ---");
        for (Food f : foods) {
            System.out.println(f);
        }
    }

    private static void showClothes() {
        if (clothes.isEmpty()) {
            System.out.println("Clothes inventory is empty.");
            return;
        }

        for (int i = 0; i < clothes.size() - 1; i++) {
            for (int j = 0; j < clothes.size() - i - 1; j++) {
                if (clothes.get(j).getSize() > clothes.get(j + 1).getSize()) {
                    Clothes temp = clothes.get(j);
                    clothes.set(j, clothes.get(j + 1));
                    clothes.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n--- Clothes Inventory ---");
        for (Clothes c : clothes) {
            System.out.println(c);
        }
    }

    private static String readNonEmptyString() {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty())
                return s;
            System.out.print("Input cannot be empty. Please enter again: ");
        }
    }

    private static int readIntMenu() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Invalid integer. Enter menu choice again: ");
            }
        }
    }

    private static int readIntInRange(int min, int max) {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max)
                    return value;
                System.out.print("Value must be between " + min + " and " + max + ". Enter again: ");
            } catch (NumberFormatException e) {
                System.out.print("Invalid integer. Enter again: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            String line = sc.nextLine().trim();
            try {
                double value = Double.parseDouble(line);
                if (value < 0) {
                    System.out.print("Value cannot be negative. Enter again: ");
                } else
                    return value;
            } catch (NumberFormatException e) {
                System.out.print("Invalid decimal number. Enter again: ");
            }
        }
    }

    private static String readDate() {
        while (true) {
            String d = sc.nextLine().trim();
            if (isValidSimpleDate(d))
                return d;
            System.out.print("Invalid date! Use YYYY-MM-DD with month 01-12 and day 01-31: ");
        }
    }

    private static boolean isValidSimpleDate(String d) {
        if (d.length() != 10 || d.charAt(4) != '-' || d.charAt(7) != '-')
            return false;

        try {
            int month = Integer.parseInt(d.substring(5, 7));
            int day = Integer.parseInt(d.substring(8, 10));
            return month >= 1 && month <= 12 && day >= 1 && day <= 31;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
