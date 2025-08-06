package dsa.algorithms;

import java.util.Arrays;

public class Algorithms {

    // Linear Search
    public int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;
            }
        }
        return -1;
    }
    // Binary Search
    public int binarySearch(int[] arr, int key) {
        int left = 0, right = arr.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (arr[mid] == key)
                return mid;
            if (arr[mid] < key)
                left = mid + 1;
            else
                right = mid - 1;
        }
        return -1;
    }
    // Jump Search
    public int jumpSearch(int[] arr, int key) {
        int n = arr.length;
        int step = (int) Math.sqrt(n);
        int prev = 0;

        while (arr[Math.min(step, n) - 1] < key) {
            prev = step;
            step += (int) Math.sqrt(n);
            if (prev >= n)
                return -1;
        }

        while (arr[prev] < key) {
            prev++;
            if (prev == Math.min(step, n))
                return -1;
        }

        if (arr[prev] == key)
            return prev;

        return -1;
    }
    // Interpolation Search
    public int interpolationSearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high && key >= arr[low] && key <= arr[high]) {
            if (low == high) {
                if (arr[low] == key) return low;
                return -1;
            }

            int pos = low + ((key - arr[low]) * (high - low)) / (arr[high] - arr[low]);

            if (arr[pos] == key)
                return pos;

            if (arr[pos] < key)
                low = pos + 1;
            else
                high = pos - 1;
        }
        return -1;
    }
    // Exponential Search
    public int exponentialSearch(int[] arr, int key) {
    if (arr[0] == key) return 0;

    int i = 1;
    while (i < arr.length && arr[i] <= key) {
        i *= 2;
    }

    int[] subArray = Arrays.copyOfRange(arr, i / 2, Math.min(i, arr.length));
    int result = binarySearch(subArray, key);
    return result == -1 ? -1 : result + i / 2;
}

    
    // Fibonacci Search
    public int fibonacciSearch(int[] arr, int key) {    
        int fibM2 = 0; // (m-2)'th Fibonacci number
        int fibM1 = 1; // (m-1)'th Fibonacci number
        int fibM = fibM2 + fibM1; // m'th Fibonacci number

        while (fibM < arr.length) {
            fibM2 = fibM1;
            fibM1 = fibM;
            fibM = fibM2 + fibM1;
        }

        int offset = -1;

        while (fibM > 1) {
            int i = Math.min(offset + fibM2, arr.length - 1);

            if (arr[i] < key) {
                fibM = fibM1;
                fibM1 = fibM2;
                fibM2 = fibM - fibM1;
                offset = i;
            } else if (arr[i] > key) {
                fibM = fibM2;
                fibM1 -= fibM2;
                fibM2 = fibM - fibM1;
            } else {
                return i;
            }
        }

        if (fibM1 == 1 && arr[offset + 1] == key) {
            return offset + 1;
        }

        return -1;
    }
// Ternary Search
public int ternarySearch(int[] arr, int key) {
    return ternarySearch(arr, 0, arr.length - 1, key);
}

private int ternarySearch(int[] arr, int left, int right, int key) {
    if (right >= left) {
        int mid1 = left + (right - left) / 3;
        int mid2 = right - (right - left) / 3;

        if (arr[mid1] == key) return mid1;
        if (arr[mid2] == key) return mid2;

        if (key < arr[mid1]) return ternarySearch(arr, left, mid1 - 1, key);
        if (key > arr[mid2]) return ternarySearch(arr, mid2 + 1, right, key);
        return ternarySearch(arr, mid1 + 1, mid2 - 1, key);
    }
    return -1;
}

public String getBubbleSortComplexity() {
    return "Time: O(n^2), Space: O(1)";
}

public String getLinearSearchComplexity() {
    return "Time: O(n), Space: O(1)";
}

public String getBinarySearchComplexity() {
    return "Time: O(log n), Space: O(1)";
}

public String getJumpSearchComplexity() {
    return "Time: O(√n), Space: O(1)";
}

public String getInterpolationSearchComplexity() {
    return "Time: O(log log n) to O(n), Space: O(1)";
}

public String getExponentialSearchComplexity() {
    return "Time: O(log i), Space: O(1)";
}

public String getFibonacciSearchComplexity() {
    return "Time: O(log n), Space: O(1)";
}

public String getTernarySearchComplexity() {
    return "Time: O(log₃ n), Space: O(log n) recursive";
}

public String getSentinelSearchComplexity() {
    return "Time: O(n), Space: O(1)";
}

}
