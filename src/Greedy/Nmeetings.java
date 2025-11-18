package Greedy;

//done on coding ninja - naukri360

import java.util.Arrays;
import java.util.Scanner;

class Meeting{
    int start,end,index;

    Meeting(int start, int end, int index){
        this.start=start;
        this.end=end;
        this.index=index;
    }
}



public class Nmeetings {
    public static int maxMeetings(int[] start, int[] end, int index){
        Meeting[]arr = new Meeting[index];

        for(int i = 0; i<index; i++){
            arr[i]=new Meeting(start[i], end[i], i);
        }

        Arrays.sort(arr, (a, b)-> {
            return a.end-b.end;
        });

        int count = 1;
        int lastendtime = arr[0].end;

        for(int i = 1; i<index; i++){
            if(arr[i].start>lastendtime){
                count++;
                lastendtime=arr[i].end;
            }

        }
        return count;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] start = new int[n];
        for(int i = 0; i<n; i++){
            start[i]=in.nextInt();
        }
        int [] end = new int [n];
        for(int i = 0; i<n; i++){
            end[i]=in.nextInt();
        }
        int index = start.length;

        System.out.print(maxMeetings(start, end, index));
    }
}
