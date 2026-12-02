class Solution {
    boolean isPal(String s){
        int i=0;int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j))
            return false;
            i++;
            j--;
        }
        return true;
    }
    public int countSubstrings(String s) {
        int l=s.length();
        int c=0;
        for(int i=0;i<l;i++){
            for(int j=i;j<l;j++){
                String sub=s.substring(i,j+1);
                if(isPal(sub))
                c++;
            }
        }
        return c;
    }
}