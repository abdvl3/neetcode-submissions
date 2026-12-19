class Solution {
    public boolean isAnagram(String s, String t) {
        var count1 = new HashMap<Character, Integer>();
        var count2 = new HashMap<Character, Integer>();

        if (s.length() != t.length())
            return false;
        
        for (int i = 0 ; i < s.length(); i++){
            count1.put(s.charAt(i), count1.getOrDefault(s.charAt(i), 0) + 1);
            count2.put(t.charAt(i), count2.getOrDefault(t.charAt(i), 0) + 1);
        
        }
        return count1.equals(count2);
    }
}
