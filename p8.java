import java.util.Scanner;
   class Demo{ 
     public static void main(String[]args){
       Scanner sc = new Scanner(System.in);
      System.out.println("Enter a num1");
        int num1 =sc. nextInt();
      System.out.println("Enter a num2");
        int num2 =sc. nextInt();
        int cube1=num1*num1*num1;
        int cube2=num2*num2*num2;
        int sum=cube1+cube2;
        int square1=num1*num1;
        int square2=num2*num2;
        int sub=square1-square2;
      System.out.println("sum of cube"+"="+sum);
      System.out.println("sub of square"+"="+sub);
  }
}
   
        