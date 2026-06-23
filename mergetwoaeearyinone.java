package Recursion;

import java.util.Arrays;

public class mergetwoaeearyinone {
    public static void main(String[] args) {
        int[] nums1 = {1,2,3,0,0,0};
        int[] nums2 = {2,5,6};
        int m = 6;
        int n = 3;
        int i =0;
        int j = 0;
        int k =0;
        int []mix = new int [m];
        if(n==0){
            return;
        }
        for(int t=0;t<(m-n);t++){
            if(nums1[i] <  nums2[j]){
                mix[k] = nums1[i];
                i++;
            }else{
                mix[k] = nums2[j];
                j++;
            }
            k++;
        }
        while( i < m-n){
            mix[k]=nums1[i];
            i++;
            k++;
        }
        while( j < n){
            mix[k]=nums2[j];
            j++;
            k++;
        }
        System.arraycopy(mix, 0, nums1, 0, m);

        System.out.println(Arrays.toString(nums1));
    }
}


