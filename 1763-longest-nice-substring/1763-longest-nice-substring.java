class Solution {
    public String longestNiceSubstring(String s) {
        if (s == null || s.length() < 2) {
            return "";
        }

        // Store all characters present in the current string for O(1) lookup
        java.util.Set<Character> charSet = new java.util.HashSet<>();
        for (char c : s.toCharArray()) {
            charSet.add(c);
        }

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            char opposite = Character.isLowerCase(c)
                    ? Character.toUpperCase(c)
                    : Character.toLowerCase(c);

            // If the matching case is missing, s cannot be nice as a whole;
            // split around index i and take the longer valid substring.
            if (!charSet.contains(opposite)) {
                String left = longestNiceSubstring(s.substring(0, i));
                String right = longestNiceSubstring(s.substring(i + 1));
                return left.length() >= right.length() ? left : right;
            }
        }

        // Every character has both cases present
        return s;
    }
}