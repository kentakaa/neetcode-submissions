class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        Map<String, List<String>> reps = new HashMap<>();
        for(String n : strs){
            int[] count = new int[26];
            for(char c : n.toCharArray() ){
                count[c-'a']++;

            }
            String key = Arrays.toString(count);
            reps.putIfAbsent(key, new ArrayList<>());
            reps.get(key).add(n);
        }
        return new ArrayList<>(reps.values());




    }
}
