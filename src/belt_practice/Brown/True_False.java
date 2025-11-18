package belt_practice.Brown;

import java.util.Scanner;

public class True_False {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        int k = in.nextInt();
        int x = Math.max(max(str, k, 'T'), max(str, k, 'F'));
        System.out.print(x);

    }

    public static int max(String str, int k, char ch){
        int left = 0;
        int zeroes = 0;
        int maxlength = 0;
        for (int right = 0; right < str.length(); right++) {
            if(str.charAt(right)==ch){
                zeroes++;
            }

            while (zeroes>k){
                if(str.charAt(left)==ch){
                    zeroes--;
                }
                left++;
            }

            maxlength=Math.max(maxlength, right-left+1);
        }
        return maxlength;
    }
}
