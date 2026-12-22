class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += count[i];
        }
        return sum;
    }
}