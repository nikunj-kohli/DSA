package belt_practice.Brown;

import java.util.Scanner;

public class PushDominoes {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        int n = str.length();
        int [] forces = new int [n];
        int force = 0;

        //left to right
        for(int i = 0; i<n; i++){
            char ch = str.charAt(i);

            if(ch=='R'){
                force = n;
            }

            else if(ch=='L'){
                force = 0;
            }

            else{
                force = Math.max(force-1, 0);
            }

            forces[i] += force;
        }

        force = 0;

        //right to left
        for(int i = n -1; i>=0; i--){
            char ch = str.charAt(i);
            if(ch=='L'){
                force = n;
            }

            else if(ch=='R'){
                force = 0;
            }

            else{
                force = Math.max(force - 1,0);
            }

            forces[i] -= force;
        }

        System.out.print(convert(forces));

    }

    public static String convert(int [] forces){
        StringBuilder str = new StringBuilder();

        for(int i = 0; i<forces.length; i++){
            if(forces[i]>0){
                str.append('R');
            }

            else if(forces[i]<0){
                str.append('L');
            }

            else{
                str.append('.');
            }
        }

        return str.toString();
    }
}
    