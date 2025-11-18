package HashMap;

import java.util.HashMap;

public class basicMap {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Hi", 22);
        map.put("Astro", 1);
        map.put("Some", 287);
        map.put("aero", 64);
//        System.out.print(map);
        for(String key : map.keySet()){
            System.out.println(key+" "+map.get(key))  ;
        }

    }
}
