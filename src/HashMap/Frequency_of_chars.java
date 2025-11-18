package HashMap;

import java.util.HashMap;
import java.util.Scanner;

public class Frequency_of_chars {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(map.containsKey(ch)){
                int of = map.get(ch);
                int nf = of + 1;
                map.put(ch, nf);
            }
            else {
                map.put(ch, 1);
            }
        }
        System.out.print(map);
        System.out.println();
        char mc = str.charAt(0);
        for(Character key : map.keySet()){
            if(map.get(key)>map.get(mc)){
                mc=key;
            }
        }
        System.out.print(mc);
    }
}
