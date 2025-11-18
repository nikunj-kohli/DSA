package belt_practice.purple;

import java.util.Scanner;

public class frequency {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String input = in.next();
        int n = input.length();


        int [] freq = new int [256]; //1

        for (int i = 0; i<n; i++){ //2
            freq[input.charAt(i)]++;
        }
//3
        int maxfreq = 0;
        int minfreq = Integer.MAX_VALUE;

        char maxchar =' ';
        char minchar =' ';
//4
        for (int i = 0; i<256; i++){
            if (freq[i]>0) {

                if (freq[i]>maxfreq){
                    maxfreq=freq[i];
                    maxchar=(char) i;
                }

                if (freq[i]<minfreq){
                    minfreq=freq[i];
                    minchar=(char) i;
                }

            }
        }
        System.out.println("Highest frequency character: " + maxchar + " " + maxfreq);
        System.out.println("Lowest frequency character: " + minchar + " " + minfreq);
    }
}
