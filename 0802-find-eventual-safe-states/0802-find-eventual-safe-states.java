class Solution // We can solve this problem using cycle detection og directed graph
{
    public boolean DFS(int u,int[][] graph,boolean[] vis,boolean[] rec)
    {
        vis[u]=true;
        rec[u]=true;
        for(int v : graph[u])
        {
            if(rec[v])
            {
                return true;
            }
            if(!vis[v])
            {
                if(DFS(v,graph,vis,rec))
                {
                    return true;
                }
            }
        }
        rec[u]=false;
        return false;
    }
    public List<Integer> eventualSafeNodes(int[][] graph) 
    {
        int V=graph.length;
        boolean[] vis = new boolean[V];
        boolean[] rec = new boolean[V];
        Arrays.fill(vis,false);
        Arrays.fill(rec,false);
      
       for(int U=0;U<V;U++)
       {
        if(!vis[U] )
        {
            DFS(U,graph,vis,rec);
        }
       }
       List<Integer> list = new ArrayList<>();
       for(int i=0;i<rec.length;i++)
       {
        if(rec[i]==false)
        {
            list.add(i);
        }
       }
       return list;
    }
}