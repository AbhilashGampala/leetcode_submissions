class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<n;i++){
            // System.out.println(ans);
            ans.append(words[i]);
            if(s.equals(ans.toString())) return true;
        }
        return false;
    }
}