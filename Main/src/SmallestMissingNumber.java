
public class SmallestMissingNumber {
    public static int findSmallestMissing(int[] nums) {
        int left = 0, right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == mid) {
                left = mid + 1;
            } else {
                
                right = mid - 1;
            }
        }

        return left;
    }

    public static void main(String[] args) {
        int[] nums = {1, 2, 3, 4, 5, 7, 8};
        int missing = findSmallestMissing(nums);
        System.out.println("Smallest missing non-negative number: " + missing);
    }
}
