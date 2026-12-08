class pair {
    String first;
    int step;
    pair(String first,int step)
    {
        this.first=first;
        this.step=step;
    }
}
class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) 
    {
        Queue<pair> q = new LinkedList<>();
        q.add(new pair(beginWord,1));
        Set<String> set = new HashSet<>();
        for(int i=0;i<wordList.size();i++)
        {
            set.add(wordList.get(i));
        }
        set.remove(beginWord);
        while(!q.isEmpty())
        {
            String f=q.peek().first;
            int s=q.peek().step;
            q.poll();
            if(f.equals(endWord)==true) return s;
            char[] newWord=f.toCharArray();
            for(char i=0;i<newWord.length;i++)
                {
                    char original = newWord[i];
                   for(char j='a';j<='z';j++)
                   {
                      newWord[i]=j;
                      String replaceword=new String(newWord);
                      if(set.contains(replaceword))
                      {
                        set.remove(replaceword);
                        q.add(new pair(replaceword,s+1));
                        
                      }
                   }
                    newWord[i]=original;
                }
        }
      return 0;
    }
}