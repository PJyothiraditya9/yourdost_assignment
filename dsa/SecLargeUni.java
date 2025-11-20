public class SecLargeUni {
    public static int secLargeUni(int[] nums) {
        Integer largest = null;
        Integer secondLargest = null;

        for (int num : nums) {
            // Skip if same as largest or second largest (to ensure unique values)
            if (largest != null && num == largest) continue;
            if (secondLargest != null && num == secondLargest) continue;

            if (largest == null || num > largest) {
                secondLargest = largest;
                largest = num;
            } else if (secondLargest == null || num > secondLargest) {
                secondLargest = num;
            }
        }

        return (secondLargest == null) ? -1 : secondLargest;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 5, 2, 5, 6, 6, 1};
        int[] arr2 = {7, 7, 7};

        System.out.println(secLargeUni(arr1)); 
        System.out.println(secLargeUni(arr2));
    }
}

