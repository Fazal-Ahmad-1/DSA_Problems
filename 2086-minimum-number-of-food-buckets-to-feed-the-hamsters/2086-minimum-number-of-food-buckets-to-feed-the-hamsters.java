class Solution {
    public int minimumBuckets(String s) {
        
        int count=0;
        HashSet<Integer>list=new HashSet<>();
        int l=s.length();
        for(int i=0;i<l;i++){
            if(s.charAt(i)=='H'){
                if(list.contains(i-1) || list.contains(i+1))
                continue;
                else{
                    if(i!=l-1 && s.charAt(i+1)!='H')
                    list.add(i+1);
                    else{
                        if(i!=0 && s.charAt(i-1)!='H')
                        list.add(i-1);
                        else
                        return -1;
                    }

                }
            }
        }
        return list.size();
    }
}