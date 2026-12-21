class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        for(int num:nums)
        {
            set.add(num);
        }
        int max=0;
        for(int num:set)
        {
            if(num==Integer.MIN_VALUE|| !set.contains(num-1))
            {
                int curr=num;
                int count=1;
                while(curr!=Integer.MAX_VALUE&&set.contains(curr+1))
                {
                    curr++;
                    count++;
                }
                 max=Math.max(max,count);
            }
        
        }
        return max;
    }
}