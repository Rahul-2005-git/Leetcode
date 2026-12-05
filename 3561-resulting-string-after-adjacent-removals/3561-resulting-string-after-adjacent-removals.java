class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            int len = sb.length();

            if (len > 0) {
                int diff = Math.abs(sb.charAt(len - 1) - current);
                if (diff == 1 || diff == 25) {
                    sb.deleteCharAt(len - 1); // O(1) removal from the end
                    continue;
                }
            }
            sb.append(current);
        }

        return sb.toString();
    }
}
