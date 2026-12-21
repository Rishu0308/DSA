class Solution {
    public int lengthOfLongestSubstring(String s) {
        int i = 0;
        int j = 0;
        int longest = 0;

        HashSet<Character> set = new HashSet<>();
        
        while(j < s.length()){
            if(set.contains(s.charAt(j))){
                set.remove(s.charAt(i));
                i++;
            }

            else{
                set.add(s.charAt(j));
                longest = Math.max(longest, j- i + 1);
                j++;
            }
        }

        return longest;
    }
}