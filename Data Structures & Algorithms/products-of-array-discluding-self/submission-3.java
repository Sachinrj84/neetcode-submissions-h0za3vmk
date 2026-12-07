class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] res= new int[nums.length];
        int totalProduct=1;
        int numzeros=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==0){
                numzeros++;
            }
            if(nums[i]!=0){
            totalProduct*=nums[i];
            }
        }
        for(int i=0;i<nums.length;i++){
            if(numzeros>=2){
                res[i]=0;
            }else if(numzeros==1 && nums[i]!=0){
                res[i]=0;
            }else if(numzeros==1 && nums[i]==0){
                res[i]=totalProduct;
            }else{
                res[i]=totalProduct/nums[i];
            }
        }
        return res;
    }
}  
