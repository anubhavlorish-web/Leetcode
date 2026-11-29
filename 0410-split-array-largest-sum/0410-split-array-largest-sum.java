class Solution {
    public boolean ispossible(int[] arr,int barrier,int k){
        int n=arr.length;
        int students=1;
        int pages=0;

        for(int i=0;i<n;i++){
            if(arr[i]>barrier) return false;
            if(arr[i]+pages > barrier){
                students+=1;
                pages=arr[i];
            }else{
                pages+=arr[i];
            }
            if(students>k) return false;
        }
        return true;
    }
    public int splitArray(int[] nums, int k) {
        int n =nums.length;
        int low=Integer.MIN_VALUE;
        int high=0;
        for (int num : nums) {
            low = Math.max(low, num);
            high += num;
        }
        int res=high;

        while(low<=high){
            int mid=low+(high-low)/2;
            if (ispossible(nums, mid, k)) {
                res = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return res;
    }
}