class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i += 2) {
            int shiftBy = chars[i] - '0';
            chars[i] = (char) (chars[i - 1] + shiftBy);
        }
        return new String(chars);
    }
}