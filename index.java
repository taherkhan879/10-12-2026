
interface Operation{
    public void calculate(int a,int b);
    
}
class Person1 implements Operation{
    @Override
    public void calculate(int a ,int b){
        System.out.println("Addition resultm is:"+ (a+b));
    }
}
class Person2 implements Operation{
    @Override
    public void calculate(int a ,int b){
        System.out.println("Subtraction resultm is:"+ (a-b));
    }
}
class Multiplication implements Operation{
    @Override
    public void calculate(int a,int b){
        System.out.println("Multiplication  is :"+(a*b));
    }
}
default void show(){
     System.out.println("calculation");
}
@FunctionalInterface
interface demo{
    void show();
}


class Main {
    public static void main(String[] args) {
        Operation forPerson1 = new Person1();
        forPerson1.calculate(5,10);
        Operation forPerson2 =new Person2();
        forPerson2.calculate(20,10);
        Operation forMultiplication=new Multiplication();
        forMultiplication.calculate(5,5);
        Operation Division=(int a,int b)->System.out.println(a/b);
        Division.calculate(6,3);
        Operation mod=(int a, int b)->System.out.println(a%b);
    mod.calculate(8,2);
    demo d=()->System.out.println("heloooooooooooooooooo");
    d.show();
     
    }
}
