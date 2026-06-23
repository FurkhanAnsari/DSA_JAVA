public class leetcode2529 {
    public static int find(int []nums , int k){
        int l =0;
        int r =nums.length-1;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(nums[mid] < k){
                l = mid +1;
            }else{
                r =mid-1;
            }

        }
        System.out.println("L: "+ l +" R: "+r);
        if(k >0){
            return l;
        }
        return r;
    }
    public static void main(String[] args) {
        int [] nums = {-3,-2,-1,0,0,1,2};
        System.out.println(find(nums,1));         //good pov indx
        System.out.println(find(nums,-1));
    }
}
