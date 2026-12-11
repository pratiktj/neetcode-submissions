class Solution {
    public boolean hasDuplicate(int[] nums) {
        int i=0;
        int j=0;
        for(i=0;i<nums.length;i++)
        {   
            for (j=0;j<nums.length;j++){
                if (i==j){
                    break;
                }
                if (nums[i]==nums[j]){
                    return true;
                }


            }
            
        }
        return false;
    }
    
 
}