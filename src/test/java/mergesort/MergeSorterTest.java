package mergesort;


import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import org.junit.jupiter.api.Test;


public class MergeSorterTest {


    @Test
    void merge_twoNonEmptySortedArrays() {
        int[] a = {1, 3, 5};
        int[] b = {2, 4, 6};
        int[] expected = {1, 2, 3, 4, 5, 6};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_withDuplicates() {
        int[] a = {1, 2, 2, 5};
        int[] b = {2, 2, 3};
        int[] expected = {1, 2, 2, 2, 2, 3, 5};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_firstArrayEmpty() {
        int[] a = {};
        int[] b = {1, 2, 3};
        int[] expected = {1, 2, 3};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_secondArrayEmpty() {
        int[] a = {1, 2, 3};
        int[] b = {};
        int[] expected = {1, 2, 3};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_bothArraysEmpty() {
        int[] a = {};
        int[] b = {};
        int[] expected = {};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_handlesNullFirstArray() {
        int[] a = null;
        int[] b = {1, 2, 3};
        int[] expected = {1, 2, 3};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_handlesNullSecondArray() {
        int[] a = {1, 2, 3};
        int[] b = null;
        int[] expected = {1, 2, 3};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }


    @Test
    void merge_bothNullArrays() {
        int[] a = null;
        int[] b = null;
        int[] expected = {};


        int[] actual = MergeSorter.mergeSort(a, b);


        assertArrayEquals(expected, actual);
    }
}





