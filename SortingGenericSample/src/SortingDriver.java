//*************************************************************************
//***You must use all the given methods without changing their signature.**
//***However, you may add new methods using the given ones if necessary.***
//*************************************************************************


import java.util.Arrays;
import java.util.Random;

public class SortingDriver {

    static Object[][] table = new Object[5][4];

    public static void main(String[] args) {

        // headers + sizes
        displayTable();

        // demo with names
        String[] names = {"Janet","Bob","Tom","Alan","Ellen","Karen","Wendy"};

        SelectionSort<String> selS = new SelectionSort<>();
        BubbleSort<String>    bubS = new BubbleSort<>();
        InsertionSort<String> insS = new InsertionSort<>();

        String[] n1 = names.clone(); selS.selectionSort(n1, 0);
        System.out.println("Selection: " + Arrays.toString(n1));

        String[] n2 = names.clone(); bubS.bubbleSort(n2, n2.length);
        System.out.println("Bubble   : " + Arrays.toString(n2));

        String[] n3 = names.clone(); insS.insertionSort(n3, n3.length);
        System.out.println("Insertion: " + Arrays.toString(n3));
        System.out.println();

        // benchmarks on integers
        SelectionSort<Integer> sel = new SelectionSort<>();
        BubbleSort<Integer>    bub = new BubbleSort<>();
        InsertionSort<Integer> ins = new InsertionSort<>();

        Random rng = new Random();

        for (int i = 1; i <= 4; i++) {
            int num = (int) Math.pow(10, i); // 10, 100, 1000, 10000

            Integer[] base = new Integer[num];
            for (int j = 0; j < num; j++) {
                base[j] = rng.nextInt(num * 10);
            }

            Integer[] a1 = base.clone();
            Integer[] a2 = base.clone();
            Integer[] a3 = base.clone();

            long t0, tSel, tBub, tIns;

            t0 = System.currentTimeMillis();
            sel.selectionSort(a1, 0);
            tSel = System.currentTimeMillis() - t0;

            t0 = System.currentTimeMillis();
            bub.bubbleSort(a2, a2.length);
            tBub = System.currentTimeMillis() - t0;

            t0 = System.currentTimeMillis();
            ins.insertionSort(a3, a3.length);
            tIns = System.currentTimeMillis() - t0;

            table[i][1] = tSel + " ms";
            table[i][2] = tBub + " ms";
            table[i][3] = tIns + " ms";
        }

        // print timing table
        System.out.printf("%-12s %-15s %-15s %-15s%n",
                table[0][0], table[0][1], table[0][2], table[0][3]);
        for (int r = 1; r <= 4; r++) {
            System.out.printf("%-12s %-15s %-15s %-15s%n",
                    table[r][0], table[r][1], table[r][2], table[r][3]);
        }
    }

    public static void displayTable() {
        table[0][0] = "Array Size";
        table[0][1] = "Selection Sort";
        table[0][2] = "Bubble Sort";
        table[0][3] = "Insertion Sort";

        table[1][0] = 10;
        table[2][0] = 100;
        table[3][0] = 1000;
        table[4][0] = 10000;
    }
}
