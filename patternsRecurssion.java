package Recursion;


import java.util.Arrays;

public class patternsRecurssion {
    public static void main(String []args){
//        triangelPattern(5);
//        trianglewitouthelper(5,0);
        int [] arr = {5,4,3,2,1};
//        int [] sbarr = bubbleSort(arr,arr.length-1,0);
//        System.out.println(Arrays.toString(sbarr));
        selectionSort(arr,arr.length,0,0);
        System.out.println(Arrays.toString(arr));
    }
    static void selectionSort(int [] arr , int r,int c,int max){
        if( r==0){
            return;
        }
        if(c < r){
            if( arr[c] > arr[max]){
                 selectionSort(arr,r,c+1,c);
            }else{

                selectionSort(arr,r,c+1,max);
            }
        } else{
            int temp = arr[max];
            arr[max] = arr[r-1];
            arr[r-1]=temp;
            selectionSort(arr,r-1,0,0);
        }

    }
    static int[] bubbleSort(int [] arr , int r,int c){
        if( r<0){
            return arr;
        }
        if(c < r){
            if(arr[c] > arr[c+1]){
                int temp = arr[c];
                arr[c] =arr[c+1];
                arr[c+1] = temp;
            }
            return bubbleSort(arr,r,c+1);
        } else{
            return bubbleSort(arr,r-1,0);
        }

    }
    static void helper(int n){
        while(n > 0){
            System.out.print("*");   // printing before calling next function as it go ahead n to 1.
            System.out.print(" ");
            n--;
        }
    }
    static void triangelPattern(int n){
        if( n < 0){
            return;
        }
        helper(n);
        System.out.println();
        triangelPattern(n-1);
    }
    static void trianglewitouthelper(int r , int c){
        if(r == 0){
            return;
        }
        if(c < r ){
            trianglewitouthelper(r,c+1);  //printing while return for 1 to n
            System.out.print("*");
            System.out.print(" ");
        }else{
            trianglewitouthelper(r-1,0);
            System.out.println();
        }
    }
}
