package org.tasks.task4;

import java.util.Scanner;

public class ClockAngleCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hours;
        int minutes;

        System.out.print("Введите часы (0-23): ");

        try {
            hours = Integer.parseInt(sc.nextLine().trim());
            System.out.print("Введите минуты (0-59): ");
            minutes = Integer.parseInt(sc.nextLine().trim());
            if (hours < 0 || hours > 23 || minutes < 0 || minutes > 59) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            System.out.println("Введено некорректное время");
            return;
        }

        double angle = getAngle(hours, minutes);
        System.out.printf("Угол между часовой и минутной стрелкой %d:%d  %.2f %n", hours, minutes, angle);
    }

    private static double getAngle(int hours, int minutes) {
        int h = hours % 12;
        double hourAngle = h * 30 + minutes * 0.5;
        int minuteAngle = minutes * 6;
        double diff = Math.abs(hourAngle - minuteAngle);
        if (diff > 180.0) diff = 360.0 - diff;
        return diff;
    }
}
