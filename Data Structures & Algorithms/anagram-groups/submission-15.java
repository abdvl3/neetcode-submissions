class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        
        var buckets = new HashMap<String,List<String>>();

        for (String word : strs){
            int[] count = new int[26];

            for (int i = 0; i < word.length(); i++)
                count[word.charAt(i) - 'a'] += 1;

            String key = Arrays.toString(count);
            buckets.putIfAbsent(key, new ArrayList<>());
            buckets.get(key).add(word);
        }
        return new ArrayList<>(buckets.values());
    }
}
