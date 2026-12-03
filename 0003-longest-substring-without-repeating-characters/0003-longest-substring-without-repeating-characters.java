class Solution {
    public int lengthOfLongestSubstring(String s) {
        int []freq = new int[128];
        int left =0;
        int totalen = 0;
        for(int right = 0; right < s.length(); right++){
            char rch = s.charAt(right);
            freq[rch]++;

            while(freq[rch] > 1){
                char lch = s.charAt(left);
                freq[lch] --;
                left++;
            }
            totalen = Math.max(totalen, right - left + 1); 

        }
        return totalen;
    }
}