class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] map=new boolean[128][128];
        for(char[] mp:mappings){
            map[mp[0]] [mp[1]]=true;
        }
        int n=s.length();
        int m=sub.length();
        for(int i=0;i<=n-m;i++){
            boolean isSub=true;
            for(int j=0;j<m;j++){
                char a=s.charAt(i+j);
                char b=sub.charAt(j);
                if(a!=b && !map[b][a]){
                    isSub=false;
                    break;
                }
            }
            if(isSub){
                return true;
            }
        }
        return false;
    }
}