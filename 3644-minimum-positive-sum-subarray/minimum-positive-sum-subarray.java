class Solution {
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int ans=Integer.MAX_VALUE;
        int n=nums.size();
        for(int i=0;i<n;i++)
        {
            int sum=0;
            for(int j=i;j<n;j++)
            {
                sum=sum+nums.get(j);
                int length=j-i+1;

                if(length>=l && length<=r)
                {
                    if(sum>0)
                    {
                        ans=Math.min(ans,sum);
                    }
                }
                if(length>=r)
                {
                    break;
                }
            }
        }
        return ans==Integer.MAX_VALUE?-1:ans;
    }
}