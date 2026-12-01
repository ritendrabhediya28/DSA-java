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
    public int makeConnected(int n, int[][] connections) 
    {
        int[] parent= new int[n];
        int[] rank = new int[n];
        Arrays.fill(rank,0);
        int compo=n;
        for(int i=0;i<n;i++)
        {
            parent[i]=i;
        }
        if(connections.length<n-1)
        {
            return -1;
        }
        for(int[] edge : connections)
        {
            int x =Find(edge[0],parent);
            int y = Find(edge[1],parent);
            if(x!=y)
            {
                Union(x, y , parent,rank);
                compo--;
            }
        }
        return compo-1;
    }
}