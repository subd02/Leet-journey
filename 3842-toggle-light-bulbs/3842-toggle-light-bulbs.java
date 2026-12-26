class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> ans= new ArrayList<>();
        for(int i=0; i<bulbs.size(); i++){
            if(!ans.contains(bulbs.get(i))){
                ans.add(bulbs.get(i));
            }else{
                ans.remove(bulbs.get(i));
            }
        }
        Collections.sort(ans);
        return ans;
    }
}