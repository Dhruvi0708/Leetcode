class Solution {
    public int pivotIndex(int[] nums) {
        int n= nums.length;
        int i=1;
        int array[]=new int[nums.length];
        int sum=nums[0];
        array[0]=nums[0];
        for(int k=1;k<n;k++){
            sum+=nums[k];
            array[i++]=sum;
        }
        for(int j=0;j<n;j++){
            if(j==0){
                if(array[n-1]-array[0]==0){
                    return 0;
                }
                
            }
            else if(j==n-1){
                if(array[n-2]==0){
                    return n-1;
                }
                
            }
            else{
                if(array[n-1]-array[j]==array[j-1]){
                    return j;
                }
            }
        }
        return -1;
    }
}