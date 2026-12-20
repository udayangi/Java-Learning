// package demo;

// public class ArrayPractice {
//     public static void main (String[] args){
//         int [] marks ={20,30,80,90,100};

//         System.out.println(marks[0]);
//         System.out.println(marks[1]);
//         System.out.println(marks[2]);       
//         System.out.println(marks[3]);
//         System.out.println(marks[4]);
//         System.out.println(marks[5]);
//         System.out.println(marks[6]);
//         }
//     }
    

// package demo;

// public class ArrayPractice {

//     public static void main(String[] args) {

//         int[] marks = {20, 30, 80, 90, 100};

//         for (int i = 2; i < marks.length; i++) {

//             System.out.println(marks[i]);

//         }
//     }
// }


package demo;

public class ArrayPractice {

    public static void main(String[] args) {

        int[] numbers = {10, 20, 30, 40, 50};

        int total = 0;

        for (int i = 0; i < numbers.length; i++) {

            total = total + numbers[i];

        }
        

        System.out.println("Total: " + total);

    }
}
