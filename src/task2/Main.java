package task2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list2 = new ArrayList<>();
        list2.add("Hello");
        list2.add("World");
        List<Integer> list3 = new ArrayList<>();
        list3.add(1);
        list3.add(2);

        printList(list2);
        printList(list3);
    }

    public static void printList(List<?> list) {
        for (Object o : list) {
            System.out.println(o);
        }
        System.out.println();
    }


}
