class Solution {
    public boolean isPrefixString(String s, String[] words) {
        
        StringBuilder current = new StringBuilder();

        for (int i = 0; i < words.length; i++) {

            current.append(words[i]);

            if (current.length() > s.length()) {
                return false;
            }

            if (current.toString().equals(s)) {
                return true;
            }
        }
    }
}