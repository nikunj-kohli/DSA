package Greedy;

import java.util.Scanner;

public class JumpGame_I {
    public static boolean canJump(int[] nums) {
        int max = 0;
        for(int i = 0; i<nums.length; i++){
            if(i>max){
                return false;
            }
            max = Math.max(max, i+nums[i]);
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int [] arr= new int[n];
        for(int i = 0; i<n; i++){
            arr[i]=in.nextInt();
        }
        System.out.print(canJump(arr));
    }
}
