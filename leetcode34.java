public class leetcode34 {public static int leftMost(int []nums , int k){
    int l =0;
    int r = nums.length-1;
    while(l<=r){
        int mid = l+(r-l)/2;
        if(nums[mid] >= k){
            r = mid -1;
        }else{
            l = mid+1;
        }
    }
    if(l > nums.length){
        return -1;
    }
    else if(nums[l] != k ){
        return -1;
    }
    return l;
}
    public static int rightMost(int []nums , int k){
        int l =0;
        int r = nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid] > k){
                r = mid -1;
            }else{
                l = mid+1;

            }
        }
        if(r < 0){
            return -1;
        }
        else if (nums[r] != k ){
            return -1;
        }
        return r;
    }

    public static void main(String[] args) {
        int [] nums = {5,7,7,8,8,10};
        int target = 0;
        int lm = leftMost(nums,target);
        int rm = rightMost(nums,target);
        System.out.println(lm +".  "+rm);
    }
}
