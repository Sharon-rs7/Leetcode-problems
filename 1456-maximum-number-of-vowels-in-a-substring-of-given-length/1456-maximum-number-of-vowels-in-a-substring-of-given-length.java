
class Solution {
    public boolean isVowels(char ch) {
        if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
            return true;
        }
        return false;
    }

    public int maxVowels(String s, int k) {
        int count = 0;
        int max_vow = 0;

        // First window
        for(int i = 0; i < k; i++) {
            if(isVowels(s.charAt(i))) {
                count++;
            }
        }

        max_vow = count;

        // Sliding window
        for(int i = k; i < s.length(); i++) {

            // Remove outgoing character
            if(isVowels(s.charAt(i-k))) {
                count--;
            }

            // Add incoming character
            if(isVowels(s.charAt(i))) {
                count++;
            }

            max_vow = Math.max(max_vow, count);
        }

        return max_vow;
    }
}
