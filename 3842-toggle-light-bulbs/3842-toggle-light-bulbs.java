class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Set<Integer> hs = new TreeSet<>();
        for(int bulb: bulbs){
            if(!hs.remove(bulb))
            hs.add(bulb);
        }
        return new ArrayList<>(hs);
    }
}