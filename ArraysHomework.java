import java.util.Scanner;

public class ArraysHomework {
    public static void main(String[] args){
        Scanner s = new Scanner(System.in);
//        1
        int[] a1 = {23, 34, 45, 56, 67, 78, 89, 67};
        int s1 = 0;
        for (int i = 0; i < a1.length; i++){
            if (i % 2 != 0) s1 += a1[i];
        }
        System.out.println("Sum of numbers at odd indices: " + s1);
        System.out.println();


//        2
        int[] a2 = new int[10];
        int d = 0;
        for (int i = 0; i < a2.length; i++){
            System.out.print("Enter number " + (i+1) + ": ");
            int num1 = s.nextInt();
            a2[i] = num1;
            if (a2[i] % 3 == 0) d++;
        }
        System.out.println("Number of values divisible by 3: " + d);
        System.out.println();


//        3
        int[] a3 = {23, 34, 67, 56, 67, 78, 89, 67};
        boolean f1 = false;
        System.out.print("Enter a value: ");
        int v1 = s.nextInt();
        for (int i = 0; i < a3.length; i++){
            if (a3[i] == v1 && !f1){
                System.out.println("Index of first matching value: " + i);
                f1 = true;
            }
        }
        System.out.println();


//        4
        int[] a4 = {23, 34, 67, 56, 67, 78, 89};
        System.out.print("Enter a limit: ");
        int l1 = s.nextInt();
        for (int i = 0; i < a4.length; i++){
            System.out.print(a4[i] + " ");
            if (a4[i] > l1) a4[i] = l1;
        }
        System.out.println();
        for (int i = 0; i < a4.length; i++){
            System.out.print(a4[i] + " ");
        }
        System.out.println();
        System.out.println();


//        5
        int[] a5 = new int[5];
        int t1 = 0;
        for (int i = 0; i < a5.length; i++){
            System.out.print("Enter a item number " + (i+1) + " price: ");
            int num2 = s.nextInt();
            a5[i] = num2;
            t1 += a5[i];
        }
        double av1 = (double) t1/5;
        System.out.println("Total: " + t1);
        System.out.println("Average: " + av1);
        System.out.println();


//        6
        int[] a6 = new int[6];
        int p1 = 0;
        for (int i = 0; i < a6.length; i++){
            System.out.print("Enter score number " + (i+1) + ": ");
            int sc1 = s.nextInt();
            while (sc1 < 0 || sc1 > 100){
                System.out.print("Invalid input! Score should be beetwen 0 and 100: ");
                sc1 = s.nextInt();
            }
            a6[i] = sc1;
            if (a6[i] >= 60) p1++;
        }
        System.out.print("Passed: " + p1);
        System.out.println();
        System.out.println();


//        7
        int[] a7 = {23, 34, 67, 56, 67, 78};
        int[] ad7 = new int[6];
        System.out.print("Array: ");
        for (int i = 0; i < a7.length; i++){
            ad7[i] = (a7[i]*2);
            System.out.print(a7[i] + " ");
        }
        System.out.print("\nDoubled array: ");
        for (int i = 0; i < a7.length; i++){
            System.out.print(ad7[i] + " ");
        }
        System.out.println();
        System.out.println();


//        8
        int[] a8 = {23, 34, 67, 56, 67, 78};
        int[] as8 = {23, 3, 67, 5, 6, 78};
        int m1 = 0;
        for (int i = 0; i < a8.length; i++){
            if (a8[i] == as8[i]) m1++;
        }
        System.out.print("Equal positions: " + m1);
        System.out.println();
        System.out.println();


//        9
        int[][] a9 = {{12, 23, 34}, {45, 56, 67}, {78, 89, 90}};
        for (int i = 0; i < a9.length; i++){
            int s2 = 0;
            for (int j = 0; j < a9[i].length; j++) {
                s2 += a9[i][j];
            }
            System.out.println("Row number " + (i+1) + " sum: " + s2);
        }
        System.out.println();


//        10
        int[][] a10 = {{12, 23, 34, 98}, {45, 56, 67, 87}, {78, 89, 90, 76}};
        for (int i = 0; i < a10.length; i++){
            int max = 0;
            for (int j = 0; j < a10[i].length; j++) {
                if (a10[i][j] > max) max = a10[i][j];
            }
            System.out.println("Row number " + (i+1) + " max value: " + max);
        }
    }
}