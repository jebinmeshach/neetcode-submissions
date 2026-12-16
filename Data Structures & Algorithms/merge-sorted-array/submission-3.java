class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int[] nums3 = new int[m+n];
        
        for(int i=0; i<m; i++)
            nums3[i] = nums1[i];

        int p=0;
        int q=0;

        for(int i=0; i<m+n; i++){
            if( q>=n || (p< m && nums3[p] < nums2[q])){
                nums1[i] = nums3[p];
                p++;
            }
            else{
                nums1[i] = nums2[q];
                q++;
            }
                
        }

        
    }
}