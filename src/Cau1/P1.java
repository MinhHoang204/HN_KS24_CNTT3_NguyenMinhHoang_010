package Cau1;

import java.util.Scanner;
public class P1 {
    public static void main(String[] args) {
        System.out.println("Nhập")
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int letters = 0;
        int edits = 0;
        int special = 0;
        boolean isPalimdrome = true;
        int n = s.length();
        for (int i = 0; i < n; i++){
            char c = s.charAt(i);
            if (Character.isLetter(c)){
                letters++;
            } else if (Character.isDigit(c)) {
                digits++;
            } else {
                special++;
            } if (i < n/2) {
                if (s.charAt(i) != s.charAt(n-1-i)) {
                    isPalmdrome = false;
                }
            }
        }

        System.out,println("Chữ cái: " + letters);
        System.out.println("Chữ số" + digits);
        System.out.println("Kí tự đăc biệt" + special);
        if(isPalimdrome){

        }
    }
}