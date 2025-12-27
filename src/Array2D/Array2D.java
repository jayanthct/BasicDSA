package Array2D;

public class Array2D {
    public static void main(String[] args) {
        int[][] arr = { { 21, 32, 6 }, { 13, 54, 14 }, { 17, 96, 104 } };
        int[][] b_arr = {{42, 7, 89},{15, 63, 2},{77, 31, 54}};
        int[][] s_arr = {{1,2,3},{4,5,6},{7,8,9}};

        System.out.println(linearSearch(arr,6));
        System.out.println(binarySearch(s_arr,6));
        System.out.println(maxElement(arr));
        System.out.println(minElement(arr));

        int[][] c_arr;
        c_arr = matrixMultiply(arr,b_arr);
        assert c_arr != null;
        for (int[] row : c_arr) {
            for (int item : row) {
                System.out.print(item + " ");
            }
            System.out.println();
        }

        System.out.println(diagonalSum(arr));
    }

    public static String linearSearch(int[][] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                if(arr[i][j] == target) {
                    String s = String.valueOf(i);
                    s+=" , ";
                    s+= String.valueOf(j);
                    return s;
                }
            }
        }
        return "not found";
    }

    public static String binarySearch(int[][] arr, int target) {
       int row =0;
       int col =arr.length-1;
       while(row < arr.length && col >= 0) {
           if(arr[row][col] == target) {
               String s = String.valueOf(row);
               s+=" , ";
               s+=String.valueOf(col);
               return s;
           }
           else if(arr[row][col] > target) {
               col--;
           }
           else if(arr[row][col] < target) {
               row++;
           }
       }
       return "not found";
    }

    public static int maxElement(int[][] arr) {
        int max = Integer.MIN_VALUE;
        for (int[] rowItem : arr) {
            for (int i : rowItem) {
                if (i > max) {
                    max = i;
                }
            }
        }
        return max;
    }

    public static int minElement(int[][] arr) {
        int min = Integer.MAX_VALUE;
        for (int[] rowItem : arr) {
            for (int i : rowItem) {
                if (i < min) {
                    min = i;
                }
            }
        }
        return min;
    }

    public static int[][] matrixMultiply(int[][] arr1, int[][] arr2) {
        if(arr1.length != arr2.length) {
            return null;
        }
        int m = arr1.length;
        int n = arr2.length;
        int[][] result = new int[m][n];
        for(int i=0; i<m; i++) {
            for(int j=0; j<n; j++) {
                for(int k=0; k<m; k++) {
                    result[i][k] += arr1[i][k] * arr2[k][j];
                }
            }
        }
        return result;
    }

    public static int diagonalSum(int[][] arr) {
        int sum = 0;
        int n = arr.length;
        for (int i = 0; i < n; i++) {
            sum += arr[i][i];
            int secondaryCol = n - 1 - i;
            if (i != secondaryCol) {
                sum += arr[i][secondaryCol];
            }
        }
        return sum;
    }
}
