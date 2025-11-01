package org.tasks.task3;

public class Converter {

    public static void convert(double celsius, int number) {
        switch (number) {
            case 1:
                double result = celsius + 273.15;
                System.out.printf("%.2f Цельсия -> %s Кельвины%n", celsius, result);
                break;
            case 2:
                double res = celsius * 9 / 5 + 32;
                System.out.printf("%.2f Цельсия -> %s Фаренгейты%n", celsius, res);
                break;
            default:
                System.out.println("Введены неправильные данные. Необходимо ввести 1 или 2");;
        }
    }
}
