class Solution {
    public boolean searchMatrix(int[][] matrix, int target){
        int n =matrix.length;
        int m= matrix[0].length;
        int row=0;
        int column=m-1;

        while(row < n && column>=0){
            if(matrix[row][column]==target){
                return true;
            }else if(matrix[row][column]>target){
                column--;
            }else{
                row++;
            }
        }
        return false;
    }
}

// class Solution {
//     public boolean bs(int[] nums, int target){
//         int n = nums.length;
//         int low=0;
//         int high=n-1;

//         while(low<=high){
//             int mid=low+(high-low)/2;
//             if(nums[mid]==target){
//                 return true;
//             }else if(nums[mid]<target){
//                 low=mid+1;
//             }else{
//                 high=mid-1;
//             }
//         }
//         return false;
//     }
//     public boolean searchMatrix(int[][] matrix, int target) {
//         int n = matrix.length;
//         for(int i=0;i<n;i++){
//             if(bs(matrix[i],target)){
//                 return true;
//             }
//         }
//         return false;
//     }
// }