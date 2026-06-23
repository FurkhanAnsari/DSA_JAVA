public class findTheIndexOfRightMost {
    public static int rightMost(int []nums, int k){
        int l=0;
        int r = nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            System.out.println(l+" "+r+" "+mid);
            if(nums[mid] > k){
                r = mid-1;
            }else{
                l = mid +1;
            }
        }
        return r;
    }
    public static int leftMost(int []nums, int k){
        int l=0;
        int r = nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            System.out.println(l+" "+r+" "+mid);
            if(nums[mid] >= k){
               r = mid -1;
            }else{
                l = mid +1;
            }
        }
        return l;
    }
    public static void main(String[] args) {
        int nums[] = {1,1,2,2,2,2,3};
        System.out.println("this is rightMost: "+rightMost(nums,4));
        System.out.println("this is the leftMost: "+leftMost(nums,4));
    }
}

