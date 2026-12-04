class Solution {
    public int largestInteger(int[] nums, int k) {
        int l=nums.length;
        int i=0;int j=k-1;
        HashMap<Integer,Integer>map=new HashMap<>();
        HashSet<Integer>set=new HashSet<>();
        while(j<l){
         for(int p=i;p<=j;p++){
            if(!set.contains(nums[p]))
            map.put(nums[p],map.getOrDefault(nums[p],0)+1);
            set.add(nums[p]);
         }
         set=new HashSet<>();
         i++;
         j++;
        }
        int max=-1;
        for(i=0;i<l;i++){
            if(map.get(nums[i])==1)
            max=Math.max(max,nums[i]);
        }
        return max;
    }
}