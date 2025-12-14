import java.util.Scanner;
 class Demo{
   public static void main(String[]args){
    Scanner sc =new Scanner(System.in);
      System.out.println("enter num1");
       int num1=sc.nextInt();
        System.out.println("enter num2");
         int num2 = sc.nextInt();
	  int square1=num1*num1;
          int cube1 =square1*num1;
          int square2=num2*num2;
          int cube2 =square2*num2;
           int sum=cube1+cube2;
            System.out.println("addition of cube:"+sum);
              int sub=square1-square2;
               System.out.println("subtraction of square:"+sub);
         }
}