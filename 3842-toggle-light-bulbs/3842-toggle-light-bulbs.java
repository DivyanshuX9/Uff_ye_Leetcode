class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Boolean> gg=new HashMap<>();
        for(int a:bulbs){
            gg.put(a,!gg.getOrDefault(a,false));
        }

        ArrayList<Integer> x=new ArrayList<>();
        for(int m:gg.keySet()){
            if(gg.get(m)){
                x.add(m);
            }
        }
        Collections.sort(x);
        return x;
    }
}