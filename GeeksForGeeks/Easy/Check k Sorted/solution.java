
class Solution {
    public boolean isKSortedArray(int[] arr, int k) {
        int n = arr.length;

        int[][] temp = new int[n][2];

        for(int i = 0; i < n; i++) {
            temp[i][0] = arr[i];
            temp[i][1] = i;
        }

        Arrays.sort(temp, (a, b) -> a[0] - b[0]);

        for(int i = 0; i < n; i++) {
            int originalIndex = temp[i][1];

            if(Math.abs(originalIndex - i) > k) {
                return false;
            }
        }

        return true;
    }
}
