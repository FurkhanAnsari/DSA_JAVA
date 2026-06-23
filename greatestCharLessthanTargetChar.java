public class greatestCharLessthanTargetChar {
    public static char findGreaterTarget(char []arr,char k){
        int l=0;
        int r = arr.length-1;
        int ans =0;
        while(l<=r){
            int mid = l+(r-l)/2;
            if(arr[mid] > k ){
                r = mid -1;
            }
            else{
                l = mid+1;
            }

        }
        if(r<0){
            return 'a';
        }
        return arr[r];
    }
    public static void main(String[] args) {
        char [] arr = {'c','e','g','k','y'};
        System.out.println(findGreaterTarget(arr, 'z'));
    }
}