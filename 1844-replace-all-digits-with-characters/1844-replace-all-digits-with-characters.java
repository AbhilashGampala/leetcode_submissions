class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        int n=s.length();
        for(int i=1;i<n;i+=2){
            char p=s.charAt(i-1);
            char ch=s.charAt(i);
            int a=ch-'0';
            char ans=(char)(p+a);
            sb.setCharAt(i,ans);
        }
        return sb.toString();
    }
}