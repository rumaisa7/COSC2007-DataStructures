
public class ceilingfinder {

	    public static int findCeiling(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        int ceiling = -1; 
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) {
                return arr[mid]; 
                } else if (arr[mid] < target) {
                left = mid + 1; 
            } else {
                ceiling = arr[mid];
                right = mid - 1; 
            }
        }
        return ceiling;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7, 9, 11};
        int target = 6;
        int result = findCeiling(arr, target);

        if (result != -1) {
            System.out.println("The ceiling of " + target + " is: " + result);
        } else {
            System.out.println("No ceiling found for " + target);
        }
    }
}
