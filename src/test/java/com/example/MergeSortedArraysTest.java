package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MergeSortedArraysTest {

    //Tests the normal case where both input arr are non empty
    @Test
    public void testBasicMerge() {
        int[] a = {0, 4, 6, 9};
        int[] b = {1, 2, 8, 11};
        int[] expected = {0, 1, 2, 4, 6, 8, 9, 11};
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    //test case where first arr is empty
    @Test
    public void testFirstArrayEmpty() {
        int[] a = {};
        int[] b = {1, 3, 5, 7};
        int[] expected = {1, 3, 5, 7};
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }
    //where second arr is empty
    @Test
    public void testSecondArrayEmpty() {
        int[] a = {2, 4, 6, 8};
        int[] b = {};
        int[] expected = {2, 4, 6, 8};
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    //test the edge case where both arr are empty
    @Test
    public void testBothArraysEmpty() {
        int[] a = {};
        int[] b = {};
        int[] expected = {};
        assertArrayEquals(expected, MergeSortedArrays.merge(a, b));
    }

    //tests that the method throws exception when one input arr is null
    @Test
    public void testNullArrays() {
        assertThrows(IllegalArgumentException.class, () -> MergeSortedArrays.merge(null, new int[]{1, 2}));
        assertThrows(IllegalArgumentException.class, () -> MergeSortedArrays.merge(new int[]{1, 2}, null));
    }
}
