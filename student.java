import java.util.Scanner;
class student{
    public static void main(String[] args){
        //creating an object of scanner
        Scanner input=new Scanner(System.in);
        //taking student name from user
        System.out.print("enter student name");
        String mystring=input.next();
        System.out.println("Entered student name"+mystring);
        //taking roll number from user
        System.out.print("Enter roll numkber");
        String mystring2= input.next();
        System.out.println("Entered roll number"+mystring2);
        //taking mobile number from user
        System.out.print("Enter student mobile number");
        int number=input.nextInt();
        System.out.println("Entered number"+number);
        //taking marks percentage from user
        System.out.print("Enter marks percentage");
        double myDouble=input.nextDouble();
        System.out.println("Entered percentage"+myDouble);
        input.close();


    }
}
