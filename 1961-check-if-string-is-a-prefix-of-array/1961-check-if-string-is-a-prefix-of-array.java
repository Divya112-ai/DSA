class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        
        for (String word : words) {
            sb.append(word);
            
            // If the current concatenated string equals s, return true
            if (sb.toString().equals(s)) {
                return true;
            }
            
            // Early exit: if the built string is already longer than s, 
            // it can never match s by adding more words
            if (sb.length() > s.length()) {
                return false;
            }
        }
        
        return false;
    }
}