//*************************************************************************
//***You must use all the given methods without changing their signature.**
//***However, you may add new methods using the given ones if necessary.***
//*************************************************************************

public class InsertionSort<T extends Comparable<T>>{

    // Recursively shift elements > key to the right, then place key
    private void insertIntoSortedPrefix(T[] a, T key, int j) {
        if (j < 0 || a[j].compareTo(key) <= 0) {
            a[j + 1] = key;
            return;
        }
        a[j + 1] = a[j];
        insertIntoSortedPrefix(a, key, j - 1);
    }

    public T[] insertionSort(T[] theArray, int n) {
        if (theArray == null || theArray.length <= 1) {
			return theArray;
		}
        if (n <= 1) {
			return theArray;
		}

        // Sort first n-1 elements
        insertionSort(theArray, n - 1);

        // Insert nth element into sorted prefix
        T key = theArray[n - 1];
        insertIntoSortedPrefix(theArray, key, n - 2);
        return theArray;
    } // end insertionSort
}
