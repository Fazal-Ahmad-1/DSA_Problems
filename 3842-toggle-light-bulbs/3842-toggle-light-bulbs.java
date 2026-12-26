class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>list=new ArrayList<>();
        TreeSet<Integer>t=new TreeSet<>();

        for(int i=0;i<bulbs.size();i++){
            if(!t.contains(bulbs.get(i)))
            t.add(bulbs.get(i));
            else
            t.remove(bulbs.get(i));
        }

        list=new ArrayList<>(t);
        return list;

    }
}