package models;

// Клас Product описує товар
public class Product {
    private int id;                // Унікальний ідентифікатор товару
    private String nazva;          // Найменування
    private String vyrobnyk;       // Виробник
    private double tsina;          // Ціна
    private int terminZberigannya; // Термін зберігання (у днях)
    private int kilkist;           // Кількість

    // Конструктор
    public Product(int id, String nazva, String vyrobnyk,
                   double tsina, int terminZberigannya, int kilkist) {
        this.id = id;
        this.nazva = nazva;
        this.vyrobnyk = vyrobnyk;
        this.tsina = tsina;
        this.terminZberigannya = terminZberigannya;
        this.kilkist = kilkist;
    }

    // toString() — як об’єкт буде виглядати у друку
    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", назва='" + nazva + '\'' +
                ", виробник='" + vyrobnyk + '\'' +
                ", ціна=" + tsina + "грн" +
                ", термін зберігання=" + terminZberigannya + " днів" +
                ", кількість=" + kilkist +
                '}';
    }

    // Геттери
    public String getNazva() { return nazva; }
    public double getTsina() { return tsina; }
    public int getTerminZberigannya() { return terminZberigannya; }
}
