class Solution {
    public String replaceDigits(String s) {
        int l=s.length();
        char alpha[]={'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<l;i++){
            if(i%2==0)
            sb.append(s.charAt(i));
            else{
            char ch=s.charAt(i-1);
            int idx=Integer.valueOf(s.charAt(i)-'0');
            char nc=alpha[ch-'a'+idx];
            sb.append(nc);
            }
        } 

        return sb.toString();
    }
}