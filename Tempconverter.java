import java.util.Scanner;
public class Tempconverter {
    public static void main(String[]args){
        Scanner Myobj = new Scanner(System.in);
        System.out.println("Enter the Temperature in celsius :");
        double celsius = Myobj.nextDouble();
        double Farenheit = (celsius*9/5)+32;
        System.out.println("Temperature in Farenheit :"+ Farenheit);
        Myobj.close();
    }
}