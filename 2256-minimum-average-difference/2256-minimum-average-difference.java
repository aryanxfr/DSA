class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long total=0;
        for(int i=0;i<n;i++){
            total+=nums[i];
        }

        long leftsum=0;
        long rightSum=total;

        long min=Long.MAX_VALUE;
        int minIndex=0;

        for(int i=0;i<n;i++){

            leftsum+=nums[i];
            rightSum-=nums[i];

            long firstAvg=leftsum/(i+1);
            long secondAvg=0;

            if(i!=n-1){
                secondAvg=rightSum/(n-i-1);
            }

            long dif=Math.abs(firstAvg-secondAvg);

            if(dif<min){
                min=dif;
                minIndex=i;
            }
        }
        return minIndex;
    }
}