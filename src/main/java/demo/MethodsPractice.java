// package demo;

// public class MethodsPractice {
//     public static void main(String[] args){
//         sayhello();
//         sayhello();
//         sayhello();


       
//     }

//     public static void sayhello(){
//         System.out.println("Hello, method");
//     }
// }

package demo;

public class MethodsPractice {

    public static void main(String[] args) {

        addNumbers(10, 20);
        addNumbers(10.55, 20.5);

    }

    public static void addNumbers(int a, int b) {
        System.out.println("Integer Sum: " + (a + b));
    }

    public static void addNumbers(double a, double b) {
        System.out.println("Double Sum: " + (a + b));
    }
}