class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mapping) {
        boolean[][] b=new boolean[124][124];
        for(int i=0;i<mapping.length;i++){
            b[mapping[i][0]][mapping[i][1]]=true;
        }
        int flag=0;
        int l=0;
        int r=sub.length()-1;
        while(r<s.length()){
            for(int i=l,j=0;i<=r;i++,j++){
                if(sub.charAt(j)!=s.charAt(i)){
                    if(b[sub.charAt(j)][s.charAt(i)])
                       flag++;
                    else{
                        flag=0;
                        break;
                    }
                }
                else flag++;
            }
            if(flag==sub.length()) return true;
            l++;
            r++;
        }
        return false;
    }
}