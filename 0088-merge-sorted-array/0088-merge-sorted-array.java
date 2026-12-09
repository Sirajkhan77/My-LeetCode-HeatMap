class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] temp = new int[m];
        for (int i=0; i<m; i++){
            temp[i]= nums1[i];
        }
        int l=0, r=0; 
        int index=0;
        while(l<m && r<n){
            if(temp[l]<nums2[r]){
                nums1[index++]= temp[l++];
            }else{
                nums1[index++] = nums2[r++];
            }
        }
        while (l<m){
            nums1[index++]= temp[l++];
        } 
        while (r<n){
                nums1[index++] = nums2[r++];
        }
    }
}