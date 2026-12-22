class Solution {
    public int minDeletion(String s, int k) {
        int[] freq=new int[26];

        for(char ch: s.toCharArray())
        {
            freq[ch-'a']++;
        }

        List<Integer> arr=new ArrayList<>();

        for(int f: freq)
        {
            if(f>0)
            {
                arr.add(f);
            }
        }

        Collections.sort(arr);

        int distinct=arr.size();
        int removeCount=Math.max(0,distinct-k);

        int deletions=0;

        for(int i=0;i<removeCount;i++)
        {
            deletions+= arr.get(i);
        }

        return deletions;
    }
}