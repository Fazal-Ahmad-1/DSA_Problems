class Solution {
    public String resultingString(String s) {
        int l=s.length();
        StringBuilder sb=new StringBuilder("");
        // int i=0;
        for(char c:s.toCharArray()){
            if(sb.length()>0){
                int diff=Math.abs(c-sb.charAt(sb.length()-1));
                if(diff==1 || diff==25){
                sb.deleteCharAt(sb.length()-1);
                continue;}
            }
            sb.append(c);
        }

        return sb.toString();
    }
}