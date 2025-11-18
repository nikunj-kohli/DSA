package belt_practice.Brown;

import java.util.Scanner;

public class PermutationS1S2 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s1 = in.nextLine();
        String s2 = in.nextLine();
        int n = s1.length();
        int m = s2.length();
        int [] map1 = new int[26];
        int [] map2 = new int[26];

        if(n>m){
            System.out.print(false);
            return;
        }

        for(int i = 0; i<n; i++){
            map1[s1.charAt(i)-'a']++;
            map2[s2.charAt(i)-'a']++;
        }

        if(isMatched(map1, map2)){
            System.out.print(true);
            return;
        }

        for(int i = 1; i<=m-n; i++){
            map2[s2.charAt(i-1)-'a']--;
            map2[s2.charAt(i+n-1)-'a']++;
            if(isMatched(map1, map2)){
                System.out.print(true);
                return;
            }

        }
        System.out.print(false);
    }

    public static boolean isMatched(int[]map1, int[]map2){
        for(int i = 0; i<26; i++){
            if(map1[i]!=map2[i]){
                return false;
            }
        }
        return true;
    }


}
