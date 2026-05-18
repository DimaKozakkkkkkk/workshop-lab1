
import java.util.Random;

public class App {

    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println("Розробник: Козак Д. С.");

        int[][] a = new int[3][3];
        int[] d = new int[a[0].length];
        Random random = new Random();

        for (int i = 0; i < d.length; i++) {
            d[i] = random.nextInt(10); // генеруємо для D (від 0 до 9)
        }

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                a[i][j] = random.nextInt(10); // генеруємо для A
            }
        }

        System.out.println("\nМасив D:");
        for (int i = 0; i < d.length; i++) {
            System.out.print(d[i] + "\t");
        }
        System.out.println(); // додаємо елемент до загальної суми

        // Виведення матриці А до перетворення
        System.out.println("\nМатриця А до перетворення:");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t"); // форматуємо табуляцією
            }
            System.out.println();
        }

        // Заміна непарних рядків матриці А на елементи масиву D.
        // Непарні рядки (1-й та 3-й) відповідають індексам 0 та 2.
        for (int i = 0; i < a.length; i++) {
            if ((i + 1) % 2 != 0) {
                for (int j = 0; j < a[i].length; j++) {
                    a[i][j] = d[j];
                }
            }
        }

        int sum = 0;
        System.out.println("\nМатриця А після перетворення:");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
                sum += a[i][j];
            }
            System.out.println();
        }

        System.out.println(
                "\nСума елементів матриці А після перетворення: " + sum
        );
    }
}