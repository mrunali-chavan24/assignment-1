import java.util.Scanner;
 class Demo{
   public static void main(String[]args){
     Scanner sc = new Scanner(System.in);
       System.out.print("enter number:");
        int num = sc.nextInt();
        int sum = 0;
        for(int i=1;i<=10;i++){
           sum = sum + i;
        }
        System.out.println(sum);
      }
}