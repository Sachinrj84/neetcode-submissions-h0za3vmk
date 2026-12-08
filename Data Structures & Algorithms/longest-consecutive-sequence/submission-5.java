class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set= new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);
        }
        int res=0;
        for(int i=0;i<nums.length;i++){
            int count=1;
            if(set.contains(nums[i]-1)){
                continue;
            }
            for(int j=1;j<=set.size();j++){
                if(set.contains(nums[i]+j)){
                    count++;
                }else{
                    break;
                }
                
            }
            if(count>res){
                res=count;
            }
        }
        return res;
    }
}
