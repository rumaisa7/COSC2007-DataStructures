package com.in28minutes.firstjavaproject;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Timer[] timers = new Timer[3];

        for (int i = 0; i < timers.length; i++) {
            System.out.print("Enter the " + (i + 1) + " Timer object (hours minutes seconds): ");
            int hours = scanner.nextInt();
            int minutes = scanner.nextInt();
            int seconds = scanner.nextInt();

            timers[i] = new Timer(hours, minutes, seconds);

            System.out.println("Timer object " + (i + 1) + " set.");
        }

        int totalHours = 0;
        int totalMinutes = 0;
        int totalSeconds = 0;

        for (Timer timer : timers) {
            totalHours += timer.getHours();
            totalMinutes += timer.getMinutes();
            totalSeconds += timer.getSeconds();
        }

        System.out.println("The total number of hours is " + totalHours);
        System.out.println("The total number of minutes is " + totalMinutes);
        System.out.println("The total number of seconds is " + totalSeconds);

        scanner.close();
    }
}


