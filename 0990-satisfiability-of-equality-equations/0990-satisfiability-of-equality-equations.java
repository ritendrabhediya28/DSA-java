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
    public boolean equationsPossible(String[] equations) 
    {
        int[] parent = new int[26];
        int[] rank = new int[26];
        Arrays.fill(rank,0);

        for(int i=0;i<26;i++)
        {
            parent[i]=i;
        }
        for(String s : equations )
        {
            if(s.charAt(1)=='=')
            {
                Union(s.charAt(0)-'a',s.charAt(3)-'a',parent,rank);
            }
        }
          for(String s : equations )
        {
            if(s.charAt(1)=='!')
            {
                int x_parent=Find(s.charAt(0)-'a',parent);
                int y_parent=Find(s.charAt(3)-'a',parent);
                if(x_parent==y_parent)
                {
                    return false;
                }
               
            }
        }
        return true;
    }
}