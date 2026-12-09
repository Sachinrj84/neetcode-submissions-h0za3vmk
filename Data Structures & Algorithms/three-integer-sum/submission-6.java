class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        Map<Integer, Integer> map= new HashMap<>();
        List<List<Integer>> res= new ArrayList<>();
        int n=nums.length;
        for(int i=0;i<n;i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);
        }
        for(int i=0;i<n;i++){
            map.put(nums[i],map.get(nums[i])-1);
            if(i>0 && nums[i]==nums[i-1]) continue;
            for(int j=i+1;j<n;j++){
                map.put(nums[j], map.get(nums[j])-1);
                if(j>i+1 && nums[j]==nums[j-1]) continue;
                int target=-(nums[i]+nums[j]);
                if(map.getOrDefault(target,0)>0){
                    res.add(Arrays.asList(nums[i], nums[j], target));
                }
            }
            for(int j=i+1;j<n;j++){
                map.put(nums[j], map.getOrDefault(nums[j],0)+1);
            }
        }
        return res;
    }
}
