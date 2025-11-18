package belt_practice.blue;

import java.util.Scanner;

public class RotatedStringPalindrome {

    public static boolean isPalindrome(String str){
        int left = 0, right = str.length()-1;
        while (left<right){
            if(str.charAt(left)!=str.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static boolean isRotated(String s){
        int n = s.length();
        String doubled = s + s;
        for(int i = 0; i<n; i++){
            String rotated = doubled.substring(i, i+n);
            if(isPalindrome(rotated)){
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        System.out.print(isRotated(str) ? "Palindrome" : "Not Palindrome");
        }
    }

