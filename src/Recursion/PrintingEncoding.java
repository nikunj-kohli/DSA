package Recursion;

import java.util.Scanner;

public class PrintingEncoding {

    static char[] alpha = {'0', 'a', 'b', 'c', 'd', 'e', 'f', 'g','h' ,'i' ,'j' ,'k' ,'l' ,'m' ,'n' ,'o' ,'p' ,'q' ,'r' ,'s' ,'t' ,'u' ,'v','w' ,'x' ,'y' ,'z'};

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        encode(str, "");
        in.close(); // Best practice to close the scanner
    }

    public static void encode(String str, String asf) {
        if(str.length() == 0){
            System.out.println(asf + " ");
            return;
        }


        else if (str.length() == 1) {
            char ch = str.charAt(0);
            if(ch == '0'){
                return;
            }
            else {
                int chv = ch - '0';
                char code = (char) ('a' + chv - 1);
                System.out.println(asf + code);
            }
        }


        else {
            char ch = str.charAt(0);
            String roq = str.substring(1);
            if(ch == '0'){
                return;
            }
            else {
                int chv = ch - '0';
                char code = (char) ('a' + chv - 1);
                encode(roq, asf + code);
            }

            String ch12 = str.substring(0, 2);
            if(Integer.parseInt(ch12) <= 26){
                String roq2 = str.substring(2);
                int ch12v = Integer.parseInt(ch12);
                char code = (char) ('a' + ch12v - 1);
                encode(roq2, asf + code);
            }
        }


    }
}
