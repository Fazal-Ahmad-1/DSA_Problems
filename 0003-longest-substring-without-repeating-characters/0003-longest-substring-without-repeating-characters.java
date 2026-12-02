class Solution {
    public int lengthOfLongestSubstring(String s) {
        int l=s.length();
        HashSet<Character>set=new HashSet<>();
        int count=0;
        int max=0;
        int i=0;int j=0;
        while(j<l){
            char ch=s.charAt(j);
            if(!set.contains(ch)){
            j++;set.add(ch);}
            else{
                max=Math.max(max,j-i);
                while(set.contains(ch)){
                set.remove(s.charAt(i));
                i++;}
            }
        }
        max=Math.max(j-i,max);
        return max;
    }
}