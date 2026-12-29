import java.util.Scanner;

class AreaPerameter{
    public static void main(String args[])
    {
        Scanner Myobj =new Scanner(System.in);
        System.out.println("Enter Length and Bredth");
        System.out.println("Enter Length:");
        double Length =Myobj.nextDouble();
        System.out.println("Enter bredth");
        double bredth =Myobj.nextDouble();
        double area =Length*bredth;
        double perimeter=2*(Length+bredth);
        System.out.println("Area of rectangle :"+ area);
        System.out.println("perimeter of the rectangle :"+ perimeter);
        Myobj.close();
    }
}