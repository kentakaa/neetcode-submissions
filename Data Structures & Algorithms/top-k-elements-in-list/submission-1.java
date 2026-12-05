class Solution {
    public int[] topKFrequent(int[] nums, int k) {
       Map<Integer, Integer> freqm = new HashMap<>();
       for(int num:nums){
       freqm.put(num,freqm.getOrDefault(num,0)+1);
       }
       List<Map.Entry<Integer,Integer>> list = new ArrayList<>(freqm.entrySet());
       list.sort((a,b) -> b.getValue() - a.getValue());
       int[] ans = new int[k];
       for(int i = 0;i<k; i ++){
        ans[i]=list.get(i).getKey();
       }
       return ans;
    }
}
