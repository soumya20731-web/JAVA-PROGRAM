import java.util.Scanner;
public class problem2 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter mark1:");
        int m1= sc.nextInt();
        
        System.out.print("enter mark2:");
        int m2= sc.nextInt();
        
        System.out.print("enter mark3:");
        int m3= sc.nextInt();
        
        int total=m1+m2+m3;
        
        float avg=total/3;
        
        System.out.println("student name");
        String name=sc.next();
        System.out.println("student roll number:");
        int roll=sc.nextInt();
        System.out.println("student name:"+name);
        System.out.println("student roll number:"+roll);
        System.out.println("marks of firts subject"+m1);
        System.out.println("marks of second subject"+m2);
        System.out.println("marks of second subject"+m3);
        System.out.println("total marks:"+total);
        System.out.println("average marks:"+avg);
        System.out.println("grade; P");
        

        
        

        

        

    }
}
