import java.util.Scanner;
class Demo{
  public static void main(String[]args){
   Scanner sc = new Scanner(System.in);
    System.out.println("enter number:");
      for(int i=1;i<=4;i++){
       for(int j=1;j<=4;j++){ 
        if(i%2==0){ 
         System.out.print("1 ");
        } else {
         System.out.print("0 ");   
     }
        System.out.println();     
     }
   }
 }
}