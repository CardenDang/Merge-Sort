package mergesort;


public final class MergeSorter {
    private MergeSorter() {}


    public static int[] mergeSort(int[] a, int[] b) {
        // If an array is null, treat it like an empty array so it still merges
        if (a == null) {
            a = new int[0];
        }
        if (b == null) {
            b = new int[0];
        }


        // Result array holds all elements from both arrays
        int[] result = new int[a.length + b.length];


        int i = 0; //index pointer for array a
        int j = 0; //index pointer for array b
        int k = 0; //index pointer for result


        // Run this until both arrays are fully merged
        while (i < a.length && j < b.length) {
            // Compare the current elements
            // Take the smaller or equal element and copy it into the result
            if (a[i] <= b[j]) {
                result[k] = a[i]; // copy a into result
                i++;              // move forward in a
            } else {
                result[k] = b[j]; // copy b into result
                j++;              // move forward in b
            }
            k++; // There should be ONE added element to the result, move forward in result
        }


        // If a or b still has leftover elements, copy them into result
        while (i < a.length) {
            result[k] = a[i];
            i++;
            k++;
        }
        while (j < b.length) {
            result[k] = b[j];
            j++;
            k++;
        }
        // Return the fully merged sorted array
        return result;
    }
}




