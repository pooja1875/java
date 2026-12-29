import java.util.Scanner;
public class interest{
    public static void main(String[]args){
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter principleamount");
        double  principleamount = Myobj.nextDouble();
        System.out.println("Enter time period :");
        double time = Myobj.nextDouble();
        System.out.println("Enter rate of interest:");
        double interest = Myobj.nextDouble();
        double simpleinterest = (principleamount*time*interest/100);
        System.out.println("Simple interest is "+ simpleinterest);
        Myobj.close();


    }
}
