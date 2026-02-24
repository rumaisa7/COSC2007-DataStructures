package com.in28minutes.firstjavaproject;

import java.util.Scanner;

//Timer class definition
class Timer {
 // Private instance variables
 private int hours;
 private int minutes;
 private int seconds;

 // No-argument constructor
 public Timer() {
     this.hours = 0;
     this.minutes = 0;
     this.seconds = 0;
 }

 // Constructor with parameters
 public Timer(int hours, int minutes, int seconds) {
     setHours(hours);
     setMinutes(minutes);
     setSeconds(seconds);
 }

 // Setter for hours
 public void setHours(int hours) {
     if (hours < 0) {
         this.hours = 0;
     } else {
         this.hours = hours;
     }
 }

 // Setter for minutes
 public void setMinutes(int minutes) {
     if (minutes < 0) {
         this.minutes = 0;
     } else {
         this.minutes = minutes;
     }
 }

 // Setter for seconds
 public void setSeconds(int seconds) {
     if (seconds < 0) {
         this.seconds = 0;
     } else {
         this.seconds = seconds;
     }
 }

 // Getter for hours
 public int getHours() {
     return hours;
 }

 // Getter for minutes
 public int getMinutes() {
     return minutes;
 }

 // Getter for seconds
 public int getSeconds() {
     return seconds;
 }
}

public class TimerTest {
 public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);

     // Create an array of 3 Timer objects
     Timer[] timers = new Timer[3];

     // Loop to prompt the user for values
     for (int i = 0; i < timers.length; i++) {
         System.out.print("Enter the " + (i + 1) + " Timer object (hours minutes seconds): ");
         int hours = scanner.nextInt();
         int minutes = scanner.nextInt();
         int seconds = scanner.nextInt();
         
         // Create a new Timer object with the given values
         timers[i] = new Timer(hours, minutes, seconds);
     }

     // Variables to hold the total hours, minutes, and seconds
     int totalHours = 0;
     int totalMinutes = 0;
     int totalSeconds = 0;

     // Sum up the hours, minutes, and seconds from all Timer objects
     for (Timer timer : timers) {
         totalHours += timer.getHours();
         totalMinutes += timer.getMinutes();
         totalSeconds += timer.getSeconds();
     }

     // Output the results
     System.out.println("The total number of hours is " + totalHours);
     System.out.println("The total number of minutes is " + totalMinutes);
     System.out.println("The total number of seconds is " + totalSeconds);

     // Close the scanner to avoid resource leaks
     scanner.close();
 }
}
