class Solution {
    public int maxArea(int[] heights) {
        int n= heights.length;
        int i=0, j=n-1;
        int res=0;
        while(i<j){
            int result=(j-i)*Math.min(heights[i], heights[j]);
            if(heights[i]<heights[j]){
                i++;
            }else if(heights[j]<heights[i]){
                j--;
            }else{
                i++;
            }
            if(result>res){
                res=result;
            }
        }
        return res;
    }
}
