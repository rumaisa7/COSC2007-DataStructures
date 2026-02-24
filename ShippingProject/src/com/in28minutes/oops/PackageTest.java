package com.in28minutes.oops;

import java.util.Scanner;

public class PackageTest {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        MyPackage package1 = new MyPackage(5, 'A');
        MyPackage package2 = new MyPackage(10, 'T');
        MyPackage package3 = new MyPackage(18, 'M');
        package1.display();
        System.out.println();
        package2.display();
        System.out.println();
        package3.display();
        System.out.println();

        InsuredPackage insuredPackage1 = new InsuredPackage(5, 'A');
        InsuredPackage insuredPackage2 = new InsuredPackage(10, 'T');
        InsuredPackage insuredPackage3 = new InsuredPackage(18, 'M');
        insuredPackage1.display();
        System.out.println();
        insuredPackage2.display();
        System.out.println();
        insuredPackage3.display();

        scanner.close();
    }
}
