class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=s.length();
        int i=0;int j=0;
        HashSet<Character>set=new HashSet<>();
        int max=0;
        while(i<=j && j<l){
            if(!set.contains(s.charAt(j)))
            {   
                set.add(s.charAt(j));
                j++;
                max=Math.max(max,j-i);
            }
            else{
                while(i<=j && set.contains(s.charAt(j)))
                {
                    set.remove(s.charAt(i));
                    i++;
                }
            }
        }

        return max;
    }
}