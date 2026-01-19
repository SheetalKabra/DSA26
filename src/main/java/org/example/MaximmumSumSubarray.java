package org.example;

public class MaximmumSumSubarray {
    public static void main(String[] args) {
        System.out.println(maxSubarrayWithON2(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4} ));
        System.out.println(maxSubarrayWithON2(new int[]{1} ));
        System.out.println(maxSubarrayWithON2(new int[]{5, 4, -1, 7, 8} ));

        System.out.println(maxSubarrayWithON(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4} ));
        System.out.println(maxSubarrayWithON(new int[]{1} ));
        System.out.println(maxSubarrayWithON2(new int[]{5, 4, -1, 7, 8} ));
    }

    public static int maxSubarrayWithON2(int[] nums){
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int N = nums.length;
       for(int i=0; i<=N-1; i++){
           sum = nums[i];
           for(int j=i+1; j<N; j++){
               if(sum > max){
                   max = sum;
               }
               sum += nums[j];
           }
           if(sum > max){
               max = sum;
           }
       }
        return max;
    }

    public static int maxSubarrayWithON(int[] nums){
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int N = nums.length;
        for(int i=0; i<N; i++){
            sum += nums[i];
            if(sum > max){
                max = sum;
            }
            if(sum < 0){
                sum = 0;
            }
        }
        return max;
    }
}
