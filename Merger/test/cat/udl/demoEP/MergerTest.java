package cat.udl.demoEP;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class MergerTest {

    private Merger merger;

    @BeforeEach
    public void setUp() {
        merger = new Merger();
    }

    @Test
    void mergeSorted_nullFirstList_throwsIAE() {
        List<Integer> list2 = Arrays.asList(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(null, list2));
    }

    @Test
    void mergeSorted_nullSecondList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, null));
    }

    @Test
    void mergeSorted_nullBothLists_throwsIAE() {
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(null, null));
    }

    @Test
    void mergeSorted_nullElementInFirstList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, null, 2, 3);
        List<Integer> list2 = Arrays.asList(7, 8, 9);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_nullElementInSecondList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, 2, 3);
        List<Integer> list2 = Arrays.asList(7, 8, 9, null);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_nullElementInBothLists_throwsIAE() {
        List<Integer> list1 = Arrays.asList(null, 1, 2, 3);
        List<Integer> list2 = Arrays.asList(7, 8, 9, null);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_notAscOrderFirstList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, 4, 3, 6);
        List<Integer> list2 = Arrays.asList(7, 8, 9);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_notAscOrderSecondList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(7, 8, 9);
        List<Integer> list2 = Arrays.asList(1, 4, 3, 6);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_notAscOrderBothLists_throwsIAE() {
        List<Integer> list2 = Arrays.asList(2, 4, 3, 6, 1);
        List<Integer> list1 = Arrays.asList(10, 7, 8, 9);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_repeatedElementsFirstList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, 3, 3, 6);
        List<Integer> list2 = Arrays.asList(7, 8, 9);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_repeatedElementsSecondList_throwsIAE() {
        List<Integer> list1 = Arrays.asList(7, 8, 9);
        List<Integer> list2 = Arrays.asList(1, 3, 3, 6);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_repeatedElementsBothLists_throwsIAE() {
        List<Integer> list1 = Arrays.asList(1, 3, 3, 6);
        List<Integer> list2 = Arrays.asList(7, 8, 9, 9);
        assertThrows(IllegalArgumentException.class, () -> merger.mergeSorted(list1, list2));
    }

    @Test
    void mergeSorted_emptyFirstList_returnsSecondList() {
        List<Integer> list1 = Collections.emptyList();
        List<Integer> list2 = Arrays.asList(7, 8, 9);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(7,8,9), list);
    }

    @Test
    void mergeSorted_emptySecondList_returnsFirstList() {
        List<Integer> list1 = Arrays.asList(7, 8, 9);
        List<Integer> list2 = Collections.emptyList();
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(7,8,9), list);
    }

    @Test
    void mergeSorted_emptyBothLists_returnsEmptyList() {
        List<Integer> list1 = Collections.emptyList();
        List<Integer> list2 = Collections.emptyList();
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(Collections.emptyList(), list);
    }

    @Test
    void mergeSorted_repeatedElementBetweenLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(1, 3, 6);
        List<Integer> list2 = Arrays.asList(3, 7, 8, 9);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1,3,6,7,8,9), list);
    }

    @Test
    void mergeSorted_repeatedElementsBetweenLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(1, 3, 6, 9);
        List<Integer> list2 = Arrays.asList(3, 7, 8, 9);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1,3,6,7,8,9), list);
    }

    @Test
    void mergeSorted_nonRepeatedElementsBetweenLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(7, 8, 9);
        List<Integer> list2 = Arrays.asList(1, 3, 6);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1,3,6,7,8,9), list);
    }

    @Test
    void mergeSorted_intercallatedElementsLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(1,100,200);
        List<Integer> list2 = Arrays.asList(50,150,250);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1, 50, 100, 150, 200, 250), list);
    }

    @Test
    void mergeSorted_intercallatedElementsListsWithNegatives_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(-4,0,8);
        List<Integer> list2 = Arrays.asList(-2,1,9);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(-4, -2, 0, 1, 8, 9), list);
    }

    @Test
    void mergeSorted_oneElementRepeatedLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(7);
        List<Integer> list2 = Arrays.asList(7);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(7), list);
    }

    @Test
    void mergeSorted_oneElementLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(7);
        List<Integer> list2 = Arrays.asList(4);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(4, 7), list);
    }

    @Test
    void mergeSorted_manyIdenticalElementsLists_returnsMergedSortedList() {
        List<Integer> list1 = Arrays.asList(1,2,3);
        List<Integer> list2 = Arrays.asList(1,2,3);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1,2,3), list);
    }

    @Test
    void mergeSorted_repeatedElementsBetweenLists_doesNotModifyOriginalFirstList() {
        List<Integer> list1 = Arrays.asList(1,2,3);
        List<Integer> list2 = Arrays.asList(2,4,5);
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(1,2,3), list1);
    }

    @Test
    void mergeSorted_repeatedElementsBetweenLists_doesNotModifyOriginalSecondList() {
        List<Integer> list1 = new ArrayList<>(List.of(1,2,3));
        List<Integer> list2 = new ArrayList<>(List.of(2,4,5));
        List<Integer> list = merger.mergeSorted(list1, list2);
        assertEquals(List.of(2,4,5), list2);
    }

}
