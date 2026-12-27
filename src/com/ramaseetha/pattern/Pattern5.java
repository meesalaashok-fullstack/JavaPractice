package com.ramaseetha.pattern;

public class Pattern5 {
    public static void main(String[] args) {
        int n=9;
        int space=n/2;
        int star=1;
        for(int i=0;i<n;i++){
            if(i<n/2){
                for(int j=0;j<space;j++){
                    System.out.print("  ");
                }
                for(int j=0;j<star;j++){
                    System.out.print("* ");
                }
                space--;
                star = star+2;
                System.out.println();
            }else{
                for(int j=0;j<space;j++){
                    System.out.print("  ");
                }
                for(int j=0;j<star;j++){
                    System.out.print("* ");
                }
                space++;
                star = star-2;
                System.out.println();
            }
        }
    }
}
/*

        *
      * * *
    * * * * *
  * * * * * * *
* * * * * * * * *
  * * * * * * *
    * * * * *
      * * *
        *

*/


