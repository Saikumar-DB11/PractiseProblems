import java.util.*;
class pp35
{
    static void main()
    {
        int number1,number2;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        number1=sc.nextInt();
        System.out.println("Enter the second number");
        number2=sc.nextInt();
        int temp=number1;
        number1=number2;
        number2=temp;
      
        
        
        System.out.println("The swapped numbers are "+number1+" and "+number2);
    }
}