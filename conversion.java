import java.util.Scanner;
public class conversion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter distance in km:");
        double km=sc.nextDouble();
         System.out.println("converting km->m");
         double meter=km*1000;
          System.out.print(+km+ "km is "+meter+" meters");
    }
}