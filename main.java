public class Pattern1 {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}

public class Pyramid {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) System.out.print(" ");
            for (int k = 1; k <= (2*i-1); k++) System.out.print("*");
            System.out.println();
        }
    }
}

import java.util.HashSet;
public class Union {
    public static void main(String[] args) {
        int[] a = {1,2,3};
        int[] b = {2,3,4};
        HashSet<Integer> set = new HashSet<>();
        for (int i : a) set.add(i);
        for (int i : b) set.add(i);
        System.out.println(set);
    }
}

public class SecondLargest {
    public static void main(String[] args) {
        int[] arr = {10,20,5,8};
        int first = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int num : arr) {
            if (num > first) {
                second = first;
                first = num;
            } else if (num > second && num != first) {
                second = num;
            }
        }
        System.out.println(second);
    }
}

public class Equilibrium {
    public static void main(String[] args) {
        int[] arr = {1,3,5,2,2};
        int total = 0, left = 0;

        for (int i : arr) total += i;

        for (int i = 0; i < arr.length; i++) {
            total -= arr[i];
            if (left == total) {
                System.out.println(i);
                return;
            }
            left += arr[i];
        }
    }
}
