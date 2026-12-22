class Solution {
    class Pair{
        int steps;
        int x;
        int y;
        Pair(int steps,int x,int y){
            this.steps=steps;
            this.x=x;
            this.y=y;
        }
    }
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n=grid.length;
        if(n==1&&grid[0][0]==0) return 1;
        if(n==1&&grid[0][0]==1) return -1;
        Queue<Pair> q=new LinkedList<>();
        if(grid[0][0]!=0) return -1;
        q.add(new Pair(1,0,0));
        int[][] dist=new int[n][n];
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++){
                dist[i][j]=(int)(1e9);
            }
        }
        dist[0][0]=0;
        while(!q.isEmpty()){
            Pair temp=q.poll();
            int steps=temp.steps;
            int x=temp.x;
            int y=temp.y;
            int x1[]={-1,-1,0,1,1,1,0,-1};
            int y1[]={0,1,1,1,0,-1,-1,-1};
            for(int i=0;i<8;i++){
                int X=x+x1[i];
                int Y=y+y1[i];
                if(X>=0&&X<n&&Y>=0&&Y<n&&grid[X][Y]==0&&steps+1<dist[X][Y]){
                    dist[X][Y]=steps+1;
                    if(X==n-1&&Y==n-1) return steps+1;
                    q.add(new Pair(steps+1,X,Y));
                }
            }
        }
        return -1;
    }
}