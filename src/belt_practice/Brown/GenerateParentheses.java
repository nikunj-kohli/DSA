package belt_practice.Brown;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class GenerateParentheses {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        List<String > result = new ArrayList<>();
        generate(n, n, "", result);
        System.out.print(result);
    }

    public static void generate(int open, int close, String str, List<String> result){
        if(open==0 && close==0){
            result.add(str);
            return;
        }

        if(open>0){
            generate(open-1, close, str+"(", result);
        }
        if(close>open){
            generate(open, close-1, str+")", result);
        }

    }


}
