class Solution {
    public int lengthOfLastWord(String s) {
        String ak[] = s.split("\\s+");
        return ak[ak.length - 1].length();
    }
}