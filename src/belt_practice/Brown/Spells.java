package belt_practice.Brown;

import java.util.Arrays;
import java.util.Scanner;

public class Spells {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] spells = new int[n];
        for (int i = 0; i < n; i++) {
            spells[i]=in.nextInt();
        }

        int m = in.nextInt();
        int [] potions = new int[m];
        for (int i = 0; i < m; i++) {
            potions[i]=in.nextInt();
        }

        Arrays.sort(potions);

        int success = in.nextInt();

        int [] result = new int[n];
        for(int i = 0; i<n; i++){
            int low = 0;
            int high = m-1;
            int index = m;
            int spell = spells[i];

            while (low<=high){
                int mid = low + (high-low)/2;
                if(spell * potions[mid] >= success){
                    index = mid;
                    high = mid-1;
                }

                else{
                    low = mid+1;
                }
            }

            result[i] = m - index;
        }


        for (int i = 0; i < n; i++) {
            System.out.print(result[i]+" ");
        }
    }
}
