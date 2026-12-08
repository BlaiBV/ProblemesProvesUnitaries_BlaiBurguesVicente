package cat.udl.demoEP;

import java.util.*;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2) throws IllegalArgumentException {
        checkNotNull(list1);
        checkNotNull(list2);

        checkNotNullElements(list1);
        checkNotNullElements(list2);

        checkAscOrderAndNotRepeatedElements(list1);
        checkAscOrderAndNotRepeatedElements(list2);

        List<Integer> l2 = removeRepeatedElementsBetweenLists(list1, list2);

        ArrayList<Integer> list = addAll(list1, l2);

        list.sort(Comparator.naturalOrder());

        return list;
    }

    private static void checkNotNullElements(List<Integer> list) throws IllegalArgumentException {
        for (Integer i: list) {
            if (i == null)
                throw new IllegalArgumentException("Almenys una de les llistes conté un element null.");
        }
    }

    private static void checkNotNull(List<Integer> list) throws IllegalArgumentException {
        if (list == null)
            throw new IllegalArgumentException("Almenys una de les llistes és null.");
    }

    private static ArrayList<Integer> addAll(List<Integer> list1, List<Integer> l2) {
        ArrayList<Integer> list = new ArrayList<>();
        list.addAll(list1);
        list.addAll(l2);
        return list;
    }

    private static List<Integer> removeRepeatedElementsBetweenLists(List<Integer> list1, List<Integer> list2) {
        ArrayList<Integer> l2 = new ArrayList<>(list2);
        l2.removeAll(list1);
        return l2;
    }

    private static void checkAscOrderAndNotRepeatedElements(List<Integer> list1) {
        ArrayList<Integer> al = new ArrayList<>(list1);
        for (int k = 0; k < list1.size()-1; k++) {
            if (al.get(k) > al.get(k + 1)) {
                throw new IllegalArgumentException("Una de les llistes no està ordenada creixentment.");
            } else if (Objects.equals(al.get(k), al.get(k + 1))) {
                throw new IllegalArgumentException("Una de les llistes té almenys un valor repetit.");
            }
        }
    }
}
