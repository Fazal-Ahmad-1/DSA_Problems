class Solution {
    public int minimumAverageDifference(int[] nums) {
        int l=nums.length;
        int pre[]=new int[l];
        int suff[]=new int[l];
        long sum=0;
        for(int i=0;i<l;i++){
            sum+=nums[i];
            int avg=(int)(sum/(i+1));
            pre[i]=avg;
        }
        sum=0;
        int k=1;
        for(int i=l-1;i>=0;i--){
            sum+=nums[i];
            int avg=(int)(sum/k);
            suff[i]=avg;
            k++;
        }
        int min=Integer.MAX_VALUE;
        int idx=-1;
        for(int i=0;i<l;i++){
            int diff=0;
            if(i+1<l)
            diff=Math.abs(pre[i]-suff[i+1]);
            else
            diff=Math.abs(pre[i]-0);
            if(diff<min){
                idx=i;
                min=diff;
            }
        }
        return idx;
    }
}