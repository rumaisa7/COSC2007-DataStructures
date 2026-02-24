//*************************************************************************
//***You must use all the given methods without changing their signature.**
//***However, you may add new methods using the given ones if necessary.***
//*************************************************************************
public class SelectionSort<T extends Comparable<T>>{

    // Given in starter (kept as-is; not used for array swaps)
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

    // NEW: divide-and-conquer min index in a[l..r], recursion depth ~ log2(n)
    private int minIndex(T[] a, int l, int r) {
        if (l == r) {
			return l;
		}
        int m = l + (r - l) / 2;
        int i1 = minIndex(a, l, m);
        int i2 = minIndex(a, m + 1, r);
        return (a[i1].compareTo(a[i2]) <= 0) ? i1 : i2;
    }

    public T[] selectionSort(T[] theArray, int step) {
        if (theArray == null || theArray.length <= 1) {
			return theArray;
		}
        if (step >= theArray.length - 1) {
			return theArray;
		}

        int minIdx = minIndex(theArray, step, theArray.length - 1);
        swap(theArray, step, minIdx);

        return selectionSort(theArray, step + 1);
    } // end selectionSort
}
