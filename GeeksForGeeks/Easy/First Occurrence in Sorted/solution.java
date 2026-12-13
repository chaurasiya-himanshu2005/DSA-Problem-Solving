class Solution {
    public int firstSearch(int[] arr, int k) {
        // Code Here
        int n = arr.length; 
        int idx = -1;
        int start = 0;
        int end = n -1;
        
        while(start<=end){
            int mid = start + (end - start)/2;
            if(arr[mid] < k) start = mid+1;
            else if(arr[mid]>k) end = mid-1;
            else{
                idx = mid;
                end = mid-1;
            }
        }
        return idx;
    }
}