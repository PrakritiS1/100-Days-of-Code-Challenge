class Solution {
    public double findMaxAverage(int[] nums, int k) {
      int l=0;
      int r=k-1;
      int n=nums.length;
      int maxAvg=0;
      int sum=0;
      for(int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxsum = sum;
      while(r<n-1){
     sum=sum-nums[l];
    l++;
    r++;
    sum=sum+nums[r];
    

     maxsum=Math.max(maxsum,sum);

      }
return (double)maxsum/k;
    }
}