package belt_practice.purple;

import java.util.Scanner;

public class compressing {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.nextLine();
        int n = input.length();

        int count = 1;
        String compressed = "";

        for(int i = 0; i<n; i++){
            if(i+1<n && input.charAt(i)==input.charAt(i+1)){
                count++;
            }
            else{
                compressed+=input.charAt(i);
                if(count>1){
                    compressed+=count;
                }
                count = 1;
            }
        }
        System.out.print(compressed);
    }
}
