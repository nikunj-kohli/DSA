package belt_practice.purple;

import java.util.Scanner;

public class removing_first_occurence {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        String word = in.nextLine();

        int n = input.length();
        int m = word.length();
        int startIndex = -1;

        //Finding index
        for (int i = 0; i<n-m+1; i++) {
            boolean found = true;

            for (int j = 0; j < m; j++) {
                if (input.charAt(i + j) != word.charAt(j)) {
                    found = false;
                    break;
                }
            }
            if(found){
                startIndex=i;
                break;
            }
        }


            //printing

            if (startIndex != -1){

                //printing before
                for(int i = 0; i<startIndex; i++){
                    System.out.print(input.charAt(i));
                }
                //printing after
                for(int i = startIndex+m; i<n; i++){
                    System.out.print(input.charAt(i));
                }
                System.out.println();

            }

            else {
                System.out.print(input);
            }


    }
}
