class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int target = 1;
        int count = 0;
        int result=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]==target){
                count++;
            }
            else{
                result = Math.max(count,result);
                count=0;
            }
        }
        result = Math.max(count,result);
        return result;
    }
}