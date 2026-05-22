// Q 3)  take an array of number as input and check if it is an array stored in ascending order ?
//        ex : {1,2,4,7} is stored in ascending order.
//             {3,4,6,2} is not stored in ascending order.


import java.util.*;

public class arrays7 {
    public static void main(String[] args) {
        Scanner j = new Scanner(System.in);
        System.out.println("kitne elements chahiye :-  ");
        int a = j.nextInt();
        int num [] = new int[a];
        System.out.println("enter your elements ");
        for(int i=0;i<a;i++) {
            num[i] = j.nextInt();
        }
        boolean isAscending = true;
            for( int i=0;i<(num.length-1);i++) {
                if( num[i]>num[i+1]){
                    isAscending = false;
                    break;
                }
                if(isAscending){
                    System.out.println("the array is stored in ascending order  ");
                }
                else{
                    System.out.println("the array is not stored in ascending order. ");
                }
                //my first update on github!
            }
            

    }
}











































































































