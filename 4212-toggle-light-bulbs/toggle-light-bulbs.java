class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] toogle=new boolean[101];
        List<Integer> ans=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++)
        {
            int bulb=bulbs.get(i);
            toogle[bulb]=!toogle[bulb];
            

        }

        for(int i=0;i<=100;i++)
        {
            if(toogle[i])
            {
                ans.add(i);
            }
        }

      return ans;
      
        
    }
}