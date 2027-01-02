class Solution {
    public int secondHighest(String s) {
        int n=s.length();
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(Character.isDigit(ch)){
                pq.add(ch-'0');
            }
        }
        if(pq.isEmpty()) return -1;
        int max=pq.poll();

        while(!pq.isEmpty()&&max==pq.peek()) pq.poll();

        if(pq.isEmpty()) return -1;

        return pq.poll();
    }
}