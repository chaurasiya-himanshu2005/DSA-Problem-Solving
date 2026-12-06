class Solution {
    int closer(int[] arr, int x) {
        // code here
       int n = arr.length;
       int start = 0, end = n-1;
       while(start<=end){
           int mid = start + (end - start)/2;
           if(arr[mid]==x) return mid;
           else if(mid-1>=start && arr[mid-1] == x) return mid-1;
           else if(mid+1<=end && arr[mid+1] == x) return mid+1;
           
           if(x<arr[mid]) end = mid-2;
           else start = mid+2;
       }
       return -1;
    }
}