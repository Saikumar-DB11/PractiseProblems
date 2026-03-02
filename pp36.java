import java.util.*;
class pp36
{
    static void main()
    {
        int side1,side2,side3;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sides of the triangle one by one");
        side1=sc.nextInt();
        side2=sc.nextInt();
        side3=sc.nextInt();
        int perimeter=side1+side2+side3;
        System.out.println("The total number of rounds the athlete will run is "+perimeter+" t complete 5km");
    }
}