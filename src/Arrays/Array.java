package Arrays;

public class Array {
    public static void main(String[] args) {
        int[] arr = {12,31,64,94,108};

        System.out.println(linearSearch(arr, 94));
        System.out.println(binarySearch(arr, 64));
        System.out.println(maxElement(arr));
        System.out.println(minElement(arr));
        reverseArray(arr);
        printArray(arr);
        System.out.println();
        reverseArray(arr);
        int[] prefixSumArray;
        prefixSumArray = prefixSum(arr);
        printArray(prefixSumArray);
        System.out.println();
        System.out.println(rangeSum(prefixSumArray,2,4));
    }

    public static int linearSearch(int[] arr, int target) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length - 1;
        while(low <= high) {
            int mid = (low + high) / 2;
            if(arr[mid] == target) {
                return mid;
            }else if(arr[mid] > target) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return -1;
    }

    public static int maxElement(int[] arr) {
        int max = Integer.MIN_VALUE;
        for (int j : arr) {
            if (j > max) {
                max = j;
            }
        }
        return max;
    }

    public static int minElement(int[] arr) {
        int min = Integer.MAX_VALUE;
        for (int j : arr) {
            if (j < min) {
                min = j;
            }
        }
        return min;
    }

    public static void reverseArray(int[] arr) {
        for(int i = 0; i < arr.length/2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
    }

    public static int[] prefixSum(int[] arr) {
        int[] prefixSum = new int[arr.length];
        prefixSum[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefixSum[i] = prefixSum[i - 1] + arr[i];
        }
        return prefixSum;
    }

    public static int rangeSum(int[] arr, int start, int end) {
        return arr[end] - arr[start];
    }

    public static void printArray(int[] arr) {
        for(int value : arr) {
            System.out.print(value + " ");
        }
    }
}
