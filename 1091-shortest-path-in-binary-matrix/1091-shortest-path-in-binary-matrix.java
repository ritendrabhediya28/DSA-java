class Solution 
{
    class pair{
        int d;
        int x;
        int y;
        pair(int d,int x,int y)
        {
            this.d=d;
            this.x=x;
            this.y=y;
        }
    }
    public boolean safestate(int x,int y,int n,int m)
    {
        if(x<n && y<m && x>=0 && y>=0)
        {
            return true;
        }
        return false;
      
    }
    public int shortestPathBinaryMatrix(int[][] grid) 
    {
        int n=grid.length;
        int m= grid[0].length;
        PriorityQueue<pair> pq = new PriorityQueue<>((a,b)-> Integer.compare(a.d,b.d));
        int[][] result = new int[n][m];
        for(int[] arr : result)
        {
          Arrays.fill(arr,Integer.MAX_VALUE);
        }
        if(grid[0][0]==1)
        {
            return -1;
        }
        pq.add(new pair(0,0,0));
        result[0][0]=0;
        int dis=1;
        List<int[]> directions = Arrays.asList(
        new int[]{-1, -1},
        new int[]{-1,  0},
        new int[]{-1,  1},
        new int[]{ 0, -1},
        new int[]{ 0,  1},
        new int[]{ 1, -1},
        new int[]{ 1,  0},
        new int[]{ 1,  1}
         );
        
        while(!pq.isEmpty())
        {
           int d__=pq.peek().d;
           int x__=pq.peek().x;
           int y__=pq.peek().y;
           pq.poll();
           
           for(int[] dir : directions)
           {
            int x_=x__+dir[0];
            int y_=y__+dir[1];

            if(safestate(x_,y_,n,m) && grid[x_][y_]==0 && d__+dis<result[x_][y_])
            {
                result[x_][y_]=d__+dis;
                pq.add(new pair(d__+1,x_,y_));
                grid[x_][y_]=1;
            }
           }
        }
        if(result[n-1][m-1]==Integer.MAX_VALUE)
        {
            return -1;
        }
        return result[n-1][m-1]+1;
    }
}