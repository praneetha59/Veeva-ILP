package exceptions;
class Demo{
    void method1(){
        int [] arr ={10,20,30};
        System.out.println(arr[10]);
    }
    void method2(){
        method1();
    }
    void method3(){
        method2();
    }
}
public class ex10 {
    public static void main(String[] args) {
        Demo d = new Demo();
        try{
            d.method3();
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
        System.out.println("Program completed");
    }
}
