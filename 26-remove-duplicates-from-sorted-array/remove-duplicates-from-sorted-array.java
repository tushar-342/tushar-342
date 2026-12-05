class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;
        int i = 0, j = 1;
        int res = 1;
      while(j < n){
            if(nums[j] == nums[j-1]){
                j++;
                continue; //skip
            }
            nums[i+1] = nums[j];
            i++;
            j++;
            res++;

        }
        return res;
    }
}