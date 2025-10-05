package mainpackage;

import models.Product;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Масив готових товарів
        Product[] products = {
                new Product(1, "Хліб", "КиївХліб", 20.5, 3, 100),
                new Product(2, "Молоко", "Галичина", 35.0, 7, 50),
                new Product(3, "Шоколад", "Рошен", 45.0, 365, 200),
                new Product(4, "Молоко", "Яготинське", 33.0, 10, 70),
                new Product(5, "Сир", "Президент", 120.0, 30, 40)
        };

        // --- а) Список товарів заданого найменування
        System.out.print("Введіть назву товару: ");
        String nazva = sc.nextLine();
        System.out.println("\n=== Товари з назвою '" + nazva + "' ===");
        printByNazva(products, nazva);

        // --- b) Список товарів заданого найменування, ціна яких не перевищує задану
        System.out.print("\nВведіть граничну ціну: ");
        double maxTsina = sc.nextDouble();
        System.out.println("\n=== Товари '" + nazva + "' з ціною <= " + maxTsina + " грн ===");
        printByNazvaAndTsina(products, nazva, maxTsina);

        // --- c) Список товарів, термін зберігання яких більше заданого
        System.out.print("\nВведіть мінімальний термін зберігання (у днях): ");
        int minTermin = sc.nextInt();
        System.out.println("\n=== Товари з терміном зберігання > " + minTermin + " днів ===");
        printByTerminZberigannya(products, minTermin);

        sc.close();
    }

    // a) список товарів заданого найменування
    public static void printByNazva(Product[] arr, String nazva) {
        for (Product p : arr) {
            if (p.getNazva().equalsIgnoreCase(nazva)) {
                System.out.println(p);
            }
        }
    }

    // b) список товарів заданого найменування, ціна яких не перевищує задану
    public static void printByNazvaAndTsina(Product[] arr, String nazva, double maxTsina) {
        for (Product p : arr) {
            if (p.getNazva().equalsIgnoreCase(nazva) && p.getTsina() <= maxTsina) {
                System.out.println(p);
            }
        }
    }

    // c) список товарів, термін зберігання яких більше заданого
    public static void printByTerminZberigannya(Product[] arr, int minTermin) {
        for (Product p : arr) {
            if (p.getTerminZberigannya() > minTermin) {
                System.out.println(p);
            }
        }
    }
}
