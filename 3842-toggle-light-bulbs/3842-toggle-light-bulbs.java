class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int num: bulbs){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        List<Integer> ans = new ArrayList<>();
        for (int num : freq.keySet()) {
            if (freq.get(num) % 2 != 0) {
                ans.add(num);
            }
        }
        Collections.sort(ans);
        return ans;

    }
}