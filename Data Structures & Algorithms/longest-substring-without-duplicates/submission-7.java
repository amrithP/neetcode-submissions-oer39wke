class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> charSet = new HashSet<>(); //fixed 256 char so s.c is o(1).
        int maxlen=0;
        int left=0;
    for(int right=0;right<s.length();right++){

        while(charSet.contains(s.charAt(right))){
            charSet.remove(s.charAt(left));
            left++;
        }

       //type these first inside the for loop 
        charSet.add(s.charAt(right));
        maxlen=Math.max(maxlen,right-left+1);

    }
    return maxlen;
    }
}
