class Solution {
    public int sum(String s){
        int sum=0;
        for(char c:s.toCharArray()){
            sum+=Integer.valueOf(c+"");
        }
        return sum;
    }
    public String digitSum(String s, int k) {
        
        while(s.length()>k){
            StringBuilder str=new StringBuilder();
            for(int i=0;i<s.length();i=i+k)
            {   if(i+k<=s.length())
                str.append(sum(s.substring(i,i+k)));
                else
                str.append(sum(s.substring(i)));
            }
            s=str.toString();
        }
        return s;
    }
}