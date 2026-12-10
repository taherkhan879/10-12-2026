import java.util.Scanner;
class Main{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
    
        String vowel="AEIOUaeiou";
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(vowel.indexOf(ch)!=-1){
                continue;
            }else{
                System.out.print(ch);
            }
        }
      
    }
}
