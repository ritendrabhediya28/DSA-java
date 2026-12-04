class Solution {
    public int networkDelayTime(int[][] times, int n, int k) 
    {
       ArrayList<ArrayList<int[]>> adj = new ArrayList<>();

       for(int i=0; i<=n;i++)
       {
        adj.add(new ArrayList<>());
       } 

       for(int[] edge : times)
       {
        int u=edge[0];
        int v= edge[1];
        int wt= edge[2];

        adj.get(u).add(new int[]{v,wt});
       }

       int[] result = new int[n+1];
       Arrays.fill(result,Integer.MAX_VALUE);
       PriorityQueue<int[]> pq = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));
       result[k]=0;
       pq.add(new int[]{k,0});

       while(!pq.isEmpty())
       {
        int[] x = pq.poll();

        int node= x[0];
        int dis=x[1];

        if(dis>result[node])
        {
            continue;
        }
        for(int[] edges : adj.get(node))
        {
            int neigh=edges[0];
            int wt = edges[1];

            if(dis+wt <result[neigh])
            {
                result[neigh]=dis+wt;
                pq.add(new int[]{neigh,dis+wt});
            }
        }
       }
       int Max=0;
       for(int i=1;i<=n;i++)
       {
        if(result[i]==Integer.MAX_VALUE)
        {
            return -1;
        }
        Max=Math.max(Max,result[i]);
       }
       return Max;
    }
}