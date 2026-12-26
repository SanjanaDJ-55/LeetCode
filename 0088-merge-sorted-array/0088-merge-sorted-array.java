class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] merged = new int[m+n];
        int k = m+n;
        for(int i =0;i<m;i++){
            merged[i] = nums1[i];
        }
        for(int j = 0;j<n;j++){
            merged[j+m] = nums2[j];
        }
        for(int i = 0;i<k;i++){
            nums1[i] = merged[i];
        }
        Arrays.sort(nums1);
        
    }
}