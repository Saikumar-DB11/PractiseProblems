import java.util.*;
class pp38
{
    static void main()
    {
        int Principal,Rate,Time;
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the Principal , rate and time");
        Principal =sc.nextInt();
        Rate=sc.nextInt();
        Time=sc.nextInt();
        double Interest=(Principal*Rate*Time)/100;
        System.out.println("The Simple interest is "+Interest+" for Principal "+Principal+", Rate of interest "+Rate+" and Time "+Time);
        
    }
}