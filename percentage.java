import java.util.Scanner;
public class percentage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Total number of subject:");
        int n=sc.nextInt();
         System.out.print("Marks of each subject(out of):");
        int m=sc.nextInt();
        System.out.print("enter marks of all subject:");
          int [] arr=new int[n];
          int sum=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
        }
        double total=m*n;
        double  percentage=((double)sum/total)*100;
          System.out.println("percentage:"+percentage+"%");
    }
}