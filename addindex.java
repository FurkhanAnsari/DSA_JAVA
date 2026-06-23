public class addindex {
    public static int findindex(int []nums, int k){
        int l =0;
        int r = nums.length;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid]>k){
                r = mid-1;
            }
            else{
                l = mid+1;
            }
        }
        return l;
    }
    public static void main(String[] args) {
        int []nums= {1,3,5,7,8,10};
        System.out.println(findindex(nums,2));
    }
}
