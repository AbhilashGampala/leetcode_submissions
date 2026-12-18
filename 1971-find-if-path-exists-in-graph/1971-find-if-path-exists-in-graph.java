class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
        int[] vis=new int[n];

        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            adj.get(edges[i][0]).add(edges[i][1]);
            adj.get(edges[i][1]).add(edges[i][0]);
        }

        dfs(source,adj,vis);

        if(vis[destination]==0) return false;
        return true;
    }
    public void dfs(int node,List<List<Integer>> adj,int[] vis){
        vis[node]=1;
        for(int i:adj.get(node)){
            if(vis[i]==0){
                dfs(i,adj,vis);
            }
        }
    }
}