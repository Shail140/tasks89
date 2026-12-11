package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task9 {

    public static int indexOf(List<Integer> list, int value) {
        int index = 0;
        for (Integer v : list) {
            if (v == value) {
                return index;
            }
            index++;
        }
        return -1;
    }

    public static List<Integer> inList1NotInList2(List<Integer> list1, List<Integer> list2) {
        List<Integer> result = new ArrayList<>();
        for (Integer v : list1) {
            if (indexOf(list2, v) == -1) {
                result.add(v);
            }
        }
        return result;
    }

    public static List<Integer> readList(Scanner sc, String name) {
        List<Integer> list = new ArrayList<>();
        System.out.print("Сколько чисел в списке " + name + ": ");
        int n = sc.nextInt();
        for (int i = 0; i < n; i++) {
            System.out.print("Число " + (i + 1) + ": ");
            list.add(sc.nextInt());
        }
        return list;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> list1 = readList(sc, "1");
        List<Integer> list2 = readList(sc, "2");

        List<Integer> result = inList1NotInList2(list1, list2);

        System.out.print("Результат: ");
        for (Integer v : result) {
            System.out.print(v + " ");
        }
        System.out.println();
    }
}
