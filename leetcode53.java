public class leetcode53 {
    public static void main(String[] args) {
        int [] nums = {-2,1,-3,4,-1,2,1,-5,4};
        int l =0;
        int r=0;
        int n = nums.length;
        int maxSum =Integer.MIN_VALUE;
        int sum=0;
        while(l<n){
            for(int i=l;i<n;i++){
                sum+=nums[i];
                System.out.println("l : "+l+" r : "+i);
//                System.out.println("this is the sum "+sum);
            }
            System.out.println("this is the sum "+sum);
            maxSum = Math.max(maxSum,sum);
            l++;
            sum=0;
        }
        System.out.println(maxSum);
    }
}
