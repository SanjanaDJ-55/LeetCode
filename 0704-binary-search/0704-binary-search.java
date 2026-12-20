class Solution {
    public int search(int[] nums, int target) {
        int n = nums.length;
        int a = 0;
        int b = n-1;
        while(a<=b){
            int m = a +(b-a)/2;
            if(target == nums[m]){
                return m;
            }
            else if(target>nums[m]){
                a = m+1;
            }
            else{
                b = m-1;
            }
        }
        return -1;
       }
       
    }
