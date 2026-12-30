class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String,Integer>map=new LinkedHashMap<>();
        for(String val:arr){
            map.put(val,map.getOrDefault(val,0)+1);
        }

        for(String val:map.keySet()){
            if(map.get(val)==1)
            k--;
            if(k==0)
            return val;
        }
        return "";
    }
}