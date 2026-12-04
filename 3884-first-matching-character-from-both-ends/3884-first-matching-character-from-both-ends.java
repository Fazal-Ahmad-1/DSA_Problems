class Solution {
    public int firstMatchingIndex(String s) {
        int l=s.length();
        int i=0;int j=l-1;
        while(i<=j){
            if(s.charAt(i)==s.charAt(j))
            return i;
            i++;
            j--;
        }
        return -1;
    }
}