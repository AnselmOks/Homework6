public class Main {
    public static void main(String[] args) {

        //Задача 1
        System.out.println("Задача 1");
        for (int i = 1; i <= 10; i++) {
            System.out.println(i);
        }

        //Задача 2
        System.out.println("Задача 2");
        for (int i = 10; i >= 1; i--) {
            System.out.println(i);
        }

        //Задача 3
        System.out.println("Задача 3");
        for (int i = 0; i <= 17; i += 2) {
            System.out.println(i);
        }

        //Задача 4
        System.out.println("Задача 4");
        for (int i = 10; i >= -10; i--) {
            System.out.println(i);
        }

        //Задача 5
        System.out.println("Задача 5");
        for (int year = 1904; year <= 2096; year += 4) {
            System.out.println("Год " + year + " является високосным");
        }

        //Задача 6
        System.out.println("Задача 6");
        for (int i = 7; i <= 98; i += 7) {
            if (i == 7) System.out.print(i);
            else System.out.print(" " + i);
        }
        System.out.println();

        //Задача 7
        System.out.println("Задача 7");
        for (int i = 1; i <= 512; i *= 2) {
            if (i == 1) System.out.print(i);
            else System.out.print(" " + i);
        }
        System.out.println();

        //Задача 8
        System.out.println("Задача 8");
        int savings = 0;
        for (int i = 1; i <= 12; i++) {
            savings += 29000;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + savings);
        }

        //Задача 9
        System.out.println("Задача 9");
        float savingsPercent = 0;
        for (int i = 1; i <= 12; i++) {
            savingsPercent += 29000;
            savingsPercent += savingsPercent * 0.01F;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + savingsPercent);
        }

        //Задача 10
        System.out.println("Задача 10");
        int multiplier = 2;
        for (int i = 1; i <= 10; i++) {
            System.out.println(multiplier + "*" + i + "=" + multiplier * i);
        }

    }
}