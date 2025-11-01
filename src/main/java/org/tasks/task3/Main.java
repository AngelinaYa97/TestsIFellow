package org.tasks.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите температуру в градусах Цельсия: ");
        double celsius;
        int number;
        try {
            celsius = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Введите номер конвертации\n 1.Кельвины\n 2.Фаренгейты\n");
            number = Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            System.out.println("Введены неправильные данные. Необходимо ввести число");
            return;
        }
        Converter.convert(celsius, number);
    }
}
