class Solution {
    public int mySqrt(int x) {
        int ans=0;
        for(int i=1;i<=x;i++)
        {
            long val=(long)i*i;

            if(val>x)
            {
                break;
            }
            ans=i;
        }
        return ans;
        
        
    }
}