package HashMap;

import java.util.HashMap;
import java.util.Scanner;

public class Common_element {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int [] arr1 = new int[n1];
        for(int i = 0; i<n1; i++){
            arr1[i]=in.nextInt();
        }
        int n2 = in.nextInt();
        int [] arr2 = new int[n2];
        for(int i = 0; i<n2; i++){
            arr2[i]=in.nextInt();
        }


        HashMap<Integer, Integer> map1 = new HashMap<>();
        for(int val : arr1){
            if(map1.containsKey(val)) {
                int of = map1.get(val);
                int nf = of+1;
                map1.put(val, nf);
            }
            else {
                map1.put(val, 1);
            }

        }

        for(int val : arr2){
            if(map1.containsKey(val)){
                System.out.print(val+" ");
                map1.remove(val);
            }
        }
    }
}
