class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        
        // Iterate only through odd indices where digits are located
        for (int i = 1; i < chars.length; i += 2) {
            // chars[i - 1] is the preceding lowercase letter
            // chars[i] - '0' converts the digit character into its integer value
            chars[i] = (char) (chars[i - 1] + (chars[i] - '0'));
        }
        
        return new String(chars);
    }
}
