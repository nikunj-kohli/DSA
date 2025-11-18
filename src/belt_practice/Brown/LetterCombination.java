package belt_practice.Brown;

import java.util.*;

public class LetterCombination {
    static HashMap<Character, String> map = new HashMap<>();
    static List<String> result = new ArrayList<>();
    static {
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        backtrack(str, 0, new StringBuilder());
        for(String as : result){
            System.out.print(as + " ");
        }
    }

    public static void backtrack(String digits, int index, StringBuilder current){
        if(index==digits.length()){
            result.add(current.toString());
            return;
        }

        char ch = digits.charAt(index);
        String strs = map.get(ch);

        for(char ass : strs.toCharArray()){
            current.append(ass);
            backtrack(digits, index+1, current);
            current.deleteCharAt(current.length()-1);
        }

    }


}
