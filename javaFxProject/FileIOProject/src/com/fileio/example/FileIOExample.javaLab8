package com.fileio.example;

import java.io.*;
import java.util.Date;

public class FileIOExample {
    public static void main(String[] args) {
        String fileName = "file1.dat";

        Date currentDate = new Date(); // Current date and time
        double doubleValue = 2.5; // A double value
        int[] intArray = {1, 2, 3, 4, 5}; // Array of five integers

        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(fileName))) {
            output.writeObject(currentDate); // Write Date object
            output.writeDouble(doubleValue); // Write double value
            output.writeObject(intArray);    // Write array of integers
            System.out.println("Data written to file successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(fileName))) {
            // Read and display the data
            Date readDate = (Date) input.readObject();
            double readDouble = input.readDouble();
            int[] readArray = (int[]) input.readObject();

            System.out.println("Data read from file:");
            System.out.println("Date: " + readDate);
            System.out.println("Double value: " + readDouble);
            System.out.print("Array: ");
            for (int value : readArray) {
                System.out.print(value + " ");
            }
            System.out.println();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }
}
