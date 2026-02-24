//*************************************************************************
//***You must use all the given methods without changing their signature.**
//***However, you may add new methods using the given ones if necessary.***
//*************************************************************************

public class BubbleSort<T extends Comparable<T>>{

    // Given in the starter (kept as-is). Not used for array swaps.
    private void swap(int x, int y) {
        int temp = x;
        x = y;
        y = temp;
    } // end swap

    // Helper: swap array elements
    private void swap(T[] a, int i, int j) {
        if (i == j) {
			return;
		}
        T tmp = a[i];
        a[i] = a[j];
        a[j] = tmp;
    }

    // One recursive bubble pass from index i up to last (where last is n-1)
    private void bubblePass(T[] a, int i, int last) {
        if (i >= last) {
			return;
		}
        if (a[i].compareTo(a[i + 1]) > 0) {
			swap(a, i, i + 1);
		}
        bubblePass(a, i + 1, last);
    }

    public T[] bubbleSort(T[] theArray, int n) {
        if (theArray == null || theArray.length <= 1) {
			return theArray;
		}
        if (n <= 1) {
			return theArray;
		}
        bubblePass(theArray, 0, n - 1);        // bubble largest to index n-1
        return bubbleSort(theArray, n - 1);    // recurse on first n-1
    } // end bubbleSort
}
