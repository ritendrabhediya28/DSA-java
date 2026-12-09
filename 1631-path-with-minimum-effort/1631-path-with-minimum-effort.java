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
    public int minimumEffortPath(int[][] heights) 
    {
        int n=heights.length;
        int m= heights[0].length;
        PriorityQueue<pair> pq = new PriorityQueue<>((a,b)-> Integer.compare(a.d,b.d));
        int[][] result = new int[n][m];
        for(int[] arr : result)
        {
          Arrays.fill(arr,Integer.MAX_VALUE);
        }
        pq.add(new pair(0,0,0));
        result[0][0]=0;
        List<int[]> directions = Arrays.asList(
        new int[]{-1,  0},
        new int[]{ 0, -1},
        new int[]{ 0,  1},
        new int[]{ 1,  0}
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
            if(x_<n && y_<m && x_>=0 && y_>=0)
            {
              int dis=Math.abs(heights[x_][y_]-heights[x__][y__]);
              int new_d=Math.max(d__,dis);
              if(new_d<result[x_][y_])
              {
                result[x_][y_]=new_d;
                pq.add(new pair(new_d,x_,y_));
              }
            }
          }
        }  
        if(result[n-1][m-1]==Integer.MAX_VALUE)
        {
            return -1;
        }
        return result[n-1][m-1]; 
    }
}