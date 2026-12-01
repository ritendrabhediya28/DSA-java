class Solution 
{
     public int  Find(int x ,int[] parent )
    {
        if(x==parent[x])
        {
            return x;
        }
        return parent[x]=Find(parent[x],parent);
    }
    public void Union(int x,int y,int[] parent ,int[] rank)
    {
        int x_parent=Find(x,parent);
        int y_parent=Find(y,parent);
        if(x_parent==y_parent)
        {
            return ;
        }
        if(rank[x_parent]>rank[y_parent])
        {
            parent[y_parent]=x_parent;
        }
        else if( rank[x_parent]<rank[y_parent])
        {
            parent[x_parent]=y_parent;
        }
        else
        {
            parent[x_parent]=y_parent;
            rank[y_parent]++;
        }
    }
    public long countPairs(int n, int[][] edges) 
    {
        int[] parent = new int[n];
        int[] rank = new int[n];
        Arrays.fill(rank,0);
        int component=n;
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
        } 

        for(int[] edge : edges)
        {
            int x = edge[0];
            int y = edge[1];
            int x_parent=Find(x,parent);
            int y_parent=Find(y,parent);
            if(x_parent != y_parent)
            {
                Union(x,y,parent,rank);
                component--;
            }
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) 
        {
           int root = Find(i, parent);
           map.put(root, map.getOrDefault(root, 0) + 1);
        }
        List<Integer> list = new ArrayList<>();
        for(int j:map.keySet())
        {
           list.add(map.get(j));
        }
        long ans=0;
        for(int j:list)
        {
          ans+=(long) j*(j-1)/2;
        }
        long result=(long) n*(n-1)/2-ans;
        return result;

    }
}