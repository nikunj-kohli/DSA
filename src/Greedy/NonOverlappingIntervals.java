package Greedy;
import java.util.*;


class NonOverlappingIntervals {
    static class Overlapping{
        int first, end;
        Overlapping(int first, int end){
            this.first=first;
            this.end=end;
        }
    }

    public static int eraseOverlapIntervals(int[][] intervals) {
        int n = intervals.length;
        Overlapping [] arr = new Overlapping[n];
        for(int i = 0; i<n; i++){
            arr[i]=new Overlapping(intervals[i][0], intervals[i][1]);
        }

        Arrays.sort(arr, (a,b)->{
            return a.end-b.end;
        });

        int count = 1;
        int last = arr[0].end;
        for(int i = 1; i<n; i++){
            if(arr[i].first>=last){
                count++;
                last=arr[i].end;
            }
        }
        return n-count;
    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int[][]matrix = new int[n][2];
        for(int i =0; i<n; i++){
            matrix[i][0]=in.nextInt();
            matrix[i][1]=in.nextInt();
        }
        int result = eraseOverlapIntervals(matrix);
        System.out.print(result);
    }
}