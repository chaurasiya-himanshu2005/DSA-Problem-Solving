class Solution {

    int countPairs(int arr[], int target) {
        // Complete the function
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = arr.length;
        int count = 0;
        for(int i = 0; i<n; i++){
            int need = target - arr[i];
            
            count += map.getOrDefault(need, 0);
            
            map.put(arr[i], map.getOrDefault(arr[i], 0)+1);
        }
        return count ;
    }
}
