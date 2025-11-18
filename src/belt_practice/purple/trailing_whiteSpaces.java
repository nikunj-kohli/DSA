package belt_practice.purple;

import java.util.Scanner;

public class trailing_whiteSpaces {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();

        //finding first non-space char
        int start=0 ,end = 0;

        while (input.charAt(start)==' '){
            start++;
        }

        //find last non-space char
        end = start;
        while (end<input.length()){
            end++;
        }

        //moveback to the last char

        end--;

        //moveback to find last non space char

        while (input.charAt(end)==' '){
            end--;
        }


        for (int i = start; i<=end; i++){
            System.out.print(input.charAt(i));
        }


    }
}
