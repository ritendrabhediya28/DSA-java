class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) 
    {
       ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

       for(int i=0; i<=n;i++)
       {
        adj.add(new ArrayList<>());
       } 

       for(int[] edge : flights)
       {
        int u=edge[0];
        int v= edge[1];
        int wt= edge[2];

        adj.get(u).add(new int[]{v,wt});
       }
       int[] result = new int[n];
       Arrays.fill(result,Integer.MAX_VALUE);
       PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[0],b[0]));
       result[src]=0;
       pq.add(new int[]{0,src,0});
       while(!pq.isEmpty())
       {
       
        int[] x = pq.poll();
        int st=x[0];
        int node= x[1];
        int dis=x[2];
        if(st>k)continue;
        for(int[] edges : adj.get(node))
        {
            int neigh=edges[0];
            int wt = edges[1];
            
            if(dis+wt <result[neigh] && st<=k)
            {
                result[neigh]=dis+wt;
                pq.add(new int[]{st+1,neigh,dis+wt});            
            }
        } 
           
       }
       if(result[dst]==Integer.MAX_VALUE)
       {
        return -1;
       }
       return result[dst];
    }
}