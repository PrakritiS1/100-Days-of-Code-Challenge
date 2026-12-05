



class Solution {
    public String resultingString(String s) {

        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (!stack.isEmpty()) {

                char top = stack.peekLast();

                if (Math.abs(top - ch) == 1 ||
                    Math.abs(top - ch) == 25) {

                    stack.removeLast();
                    continue;
                }
            }

            stack.addLast(ch);
        }

        StringBuilder ans = new StringBuilder();

        for (char ch : stack) {
            ans.append(ch);
        }

        return ans.toString();
    }
}
