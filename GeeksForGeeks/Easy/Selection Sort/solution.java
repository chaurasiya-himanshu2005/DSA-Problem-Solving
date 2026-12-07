class Solution {
    void selectionSort(int[] arr) {
        // code here
        int n = arr.length;
        for(int i=0; i<n-1; i++){
            int max = Integer.MIN_VALUE, maxdx = -1;
            for(int j=0; j<n-i; j++){
                if(arr[j] > max){
                    max = arr[j];
                    maxdx = j;
                }
            }
            int temp = arr[n-1-i];
            arr[n-1-i] = arr[maxdx];
            arr[maxdx] = temp;
        }
    }
}