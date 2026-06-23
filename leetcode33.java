public class leetcode33 {
    public static void main(String[] args) {
        int [] nums = {4,5,6,7,0,1,2};
        int target =0;
        int l =0;
        int r =nums.length-1;
        while(r>l){
            if(nums[r]==target){
                System.out.println(r);
            }
            r--;
            if(nums[l] == target){
                System.out.println(l);
            }
            l++;
        }
//        System.out.println(-1);
    }
}
