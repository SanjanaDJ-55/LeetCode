class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        for(int i =0;i<n;i++){
            nums1[i+m] = nums2[i];
        }
        /*int[] merged = new int[m+n];
        int k =m+n;
        for(int i =0;i<m;i++){
            merged[i] = nums1[i];
        }
        for(int i = 0;i<n;i++){
            merged[i+m] = nums2[i];
        }
        for(int i =0;i<k;i++){
            nums1[i] = merged[i];
        }*/
        Arrays.sort(nums1);
    }
}