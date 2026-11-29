// BINARY SEARCH
class Solution {
    public int finddays(int[] weights , int cap){
        int n =weights.length;
        int days=1;
        int load=0;
        for(int i=0;i<n;i++){
            if (weights[i] + load > cap) {
                days += 1;
                load = weights[i];
            } else {
                load += weights[i];
            }
        }
        return days;
    }
    public int shipWithinDays(int[] weights, int days){
        int low=Integer.MIN_VALUE;
        int high=0;
        for (int weight : weights) {
            low = Math.max(low, weight);
            high += weight;
        }

        while(low<=high){
            int mid=low+(high-low)/2;
            int noofdays= finddays(weights,mid);
            if (noofdays <= days) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }
}
// LINEAR SEARCH
// class Solution {
//     public int ls(int[] wt, int cap){
//         int n = wt.length;
//         int days=1;
//         int load=0;

//         for(int i=0;i<n;i++){
//             if(load+wt[i]>cap){
//                 days=days+1;
//                 load=wt[i];
//             }else{
//                 load+=wt[i];
//             }
//         }
//         return days;
//     }
//     public int shipWithinDays(int[] weights, int days) {
//         int n =weights.length;
//         int maxi=Integer.MIN_VALUE;
//         int sum=0;
//         for (int i = 0; i < n; i++) {
//             sum += weights[i];
//             maxi = Math.max(maxi, weights[i]);
//         }
//         for (int cap = maxi; cap <= sum; cap++) {
//             int reqdays = ls(weights, cap);
//             if (reqdays <= days) {
//                 return cap;
//             }
//         }
//         return -1;
//     }
// }