package BackTracking;
//generalized abbreviation on naukri.com

import java.util.Scanner;

public class PrintAbbreviation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        printing(str, "", 0,0);

    }
    public static void printing(String str, String ans, int count, int position){
        if(position==str.length()){
            if(count==0) {
                System.out.println(ans);
            }
            else{
                System.out.println(ans+count);
            }
                return;
        }
        if(count>0){
        printing(str, ans+count+str.charAt(position), 0, position+1);
        }
        else{
            printing(str, ans+str.charAt(position), 0, position+1);
        }
        printing(str, ans, count+1, position+1);

    }

}
