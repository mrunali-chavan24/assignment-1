import java.util.Scanner;
class Demo{
  public static void main(String[]args){
   Scanner sc =new Scanner(System.in);
    System.out.println("enter number");
    int num1 = sc.nextInt();
    System.out.println("entered number"); 
    int num2 = sc.nextInt();
    int sum = num1+num2;
    System.out.println("addition of number:"+sum);
    
    int sum1 = num1-num2;
    System.out.println("subtraction of number:"+sum1);
   
    int sum2 = num1*num2;
    System.out.println("multiplication of number:"+sum2);

    int sum3 = num1/num2;
    System.out.println("division of number:"+sum3);

     }
}