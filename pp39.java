import java.util.*;
class pp39
{
    static void main()
    {
       double weight;
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter the weight in pounds");
        weight=sc.nextDouble();
       double temp=weight;
        weight*=2.2;
        System.out.println("The weight of the person in pounds is "+temp+" and in kg is "+weight);
    }
}