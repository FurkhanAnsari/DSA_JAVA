package Recursion;

import java.util.ArrayList;

public class RecurssionArrays {
    public static void main(String[] args) {
//        int [] arr = {4,3,1,4,4,5};
//        System.out.println(findArrSorte(arr,0));
//        System.out.println(findElementInedx(arr,0,111111));
//        ArrayList<Integer> list = new ArrayList<>();
//        System.out.println(findAllIndexesOfElement(arr,0,4,list));
//        System.out.println(findAllIndexesOfElement2(arr,0,4));
        int [] rarr = {5,6,7,8,1,2,3,4};
        System.out.println(rotatedArray(rarr,9,0,rarr.length-1));
     }
    static int rotatedArray(int [] arr , int target , int l,int r){
        if(l>r){
            return -1;
        }
        int mid = l + (r-l)/2;
        if(arr[mid] == target){
            return mid;
        }
        if(arr[l] <= arr[mid]){
            if(target >= arr[l] && target <= arr[mid]){
                return rotatedArray(arr,target,l,mid-1);
            }else{
                return rotatedArray(arr,target,mid+1,r);
            }
        }
        if(target >= arr[mid] && target <= arr[r] ){
            return rotatedArray(arr,target,mid+1,r);
        }else{
            return rotatedArray(arr,target,l,mid-1);
        }
    }
    static ArrayList<Integer> findAllIndexesOfElement(int []arr, int i, int target, ArrayList<Integer> list ){
        if( i == arr.length){
            return list;
        }
        if( arr[i] == target){
            list.add(i);
        }
        return findAllIndexesOfElement( arr,i+1 ,target,list);
    }
    static ArrayList<Integer> findAllIndexesOfElement2(int []arr, int i, int target){
        ArrayList<Integer> list = new ArrayList<>();
        if( i == arr.length){
            return list;
        }
        // this will contains ans for that fucntion call only
        if( arr[i] == target){
            list.add(i);
        }
        ArrayList<Integer> ansFormBelowCalls = findAllIndexesOfElement2( arr,i+1 ,target);
        ansFormBelowCalls.addAll(list);
        return ansFormBelowCalls;
    }
    private static int findElementInedx(int[] arr, int i,int target) {
        if( i >= arr.length){
            return -1;
        }
        if(arr[i] == target ){
            return i;
        }
        return findElementInedx(arr,i+1,target);
    }

    private static boolean findArrSorte(int[] arr, int i) {
        if(i == arr.length-1){
            return true;
        }
//        if( arr[i] < arr[i+1]){
//            return findArrSorte(arr,i+1);
//        }
        // one liner code of the above if condition
        return arr[i] < arr[i+1] && findArrSorte(arr,i+1);
    }
}
