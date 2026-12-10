




import java.util.Scanner;
class Main {
    public static void main(String[] args) { 
        // Write your code here
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        System.out.print(s.substring(0,2));
        for(int i=2;i<=s.length()-3;i++){
            System.out.print("*");
        }
        System.out.print(s.substring(s.length()-2,s.length()));
    }
}
