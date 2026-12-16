class Solution {
    public int[] productExceptSelf(int[] nums) {
        int iSize = nums.length;
        int[] output = new int[iSize];

       
        int iLeft = 1;
        for (int i = 0; i < iSize; i++) {
            output[i] = iLeft;
            iLeft = iLeft * nums[i];
        }

       
        int iRight = 1;
        for (int i = iSize - 1; i >= 0; i--) {
            output[i] = output[i] * iRight;
            iRight = iRight * nums[i];
        }

        return output;
    }
}
