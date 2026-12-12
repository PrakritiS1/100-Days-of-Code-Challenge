class Solution {
    public boolean canMakeSubsequence(String s, String t) {
       int i0 = 0;
int i1 = 0;

for (int j = 0; j < t.length(); j++) {

    if (i1 < s.length() &&
        s.charAt(i1) == t.charAt(j)) {
        i1++;
    }

    i1 = Math.max(i1, i0 + 1);

    if (i0 < s.length() &&
        s.charAt(i0) == t.charAt(j)) {
        i0++;
    }

    if (i1 >= s.length()) {
        return true;
    }
}

return false; 
    }
}