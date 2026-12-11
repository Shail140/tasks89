package org.example;

import java.util.Scanner;

public class Task8 {

    public static boolean equalRows(int[][] a, int i, int j) {
        for (int k = 0; k < a[i].length; k++) {
            if (a[i][k] != a[j][k]) {
                return false;
            }
        }
        return true;
    }

    public static int[][] removeRepeatRows(int[][] a) {
        int[][] temp = new int[a.length][];
        int count = 0;

        for (int i = 0; i < a.length; i++) {
            if (i == 0 || !equalRows(a, i, i - 1)) {
                temp[count] = a[i];
                count++;
            }
        }

        int[][] result = new int[count][];
        for (int i = 0; i < count; i++) {
            result[i] = temp[i];
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Сколько строк: ");
        int rows = sc.nextInt();
        System.out.print("Сколько столбцов: ");
        int cols = sc.nextInt();

        int[][] a = new int[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print("a[" + i + "][" + j + "] = ");
                a[i][j] = sc.nextInt();
            }
        }

        int[][] b = removeRepeatRows(a);

        System.out.println("Результат:");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
    }
}
