import java.util.Scanner;
class MAin{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        StringBuilder a=new StringBuilder();
        for(int i=s.length()-1;i>=0;i--){
            a.append(s.charAt(i));
        }
       
        String reversed=a.toString();
        if (reversed.equalsIgnoreCase(s)){
         System.out.println("True");
    }else{
         System.out.println("False");
    }
    }
    
}
