class Solution {
    public int findDuplicate(int[] nums) {
        int i=0;
        while (true)
        {
            int index=Math.abs(nums[i]);
            if (nums[index]<0)
                return index;
            nums[index]=-nums[index];
            i=index;
        }
    }
}