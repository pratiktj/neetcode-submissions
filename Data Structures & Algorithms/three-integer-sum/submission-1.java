class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        int i=0,j=0,k=0,iSum=0;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
         
        for(i=0;i<=nums.length-3;i++)
        { if (i > 0 && nums[i] == nums[i - 1]) continue; // skip duplicate i
            for(j=i+1;j<=nums.length-2;j++)
            {  if (j > i + 1 && nums[j] == nums[j - 1]) continue; 
                for(k=j+1;k<nums.length;k++)
                { if (k > j + 1 && nums[k] == nums[k - 1]) continue;
                   iSum=nums[i]+nums[j]+nums[k];

                   if(iSum==0)
                  {
                   result.add(Arrays.asList(nums[i], nums[j], nums[k]));
                  }
                }
                

            }
        }
         
         return result;
    }
}
