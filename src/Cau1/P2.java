package Cau1;

import java.util.Scanner;
public class P2 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int binary = sc.nextInt();
        for (int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        boolean symetric = true;
        for (int i =0; i < n/2; i++){
            if (a[i] = a[n-1-i]) {
                symetric = false;
                break;
            }
        }

        if(symetric) {
            System.out.println("Mảng đối xứng");
            System.out.println("Độ dài tăng liên tiếp dài nhất:" + binary);
        } else {
            System.out.println("Mảng không đối xứng");
        }
        int maxCount = 0;
        int result = a[0];

        for (int i = 0; i < n; i++){
            int count = 0;
            for (int j = 0; j < n; j++){

            }
        }

        if (count > maxCount){
            maxCount = count;
            result = a[i];
        }
    }
}