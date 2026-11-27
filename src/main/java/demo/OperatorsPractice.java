package demo;

public class OperatorsPractice {
    public static void main(String[] args) {
        int num1 =20;
        int num2= 10;

        int addition =num1+num2;
        int substraction = num1-num2;
        int multiplication = num1*num2;
        int division = num1/num2;
        int modulus = num1%3;

        System.out.println("addition =" +addition);
        System.out.println("substraction =" +substraction);
        System.out.println("multiplication =" +multiplication);
        System.out.println("division =" +division);
        System.out.println("modulus =" +modulus);

        int age = 25;

        System.out.println(age > 18);
        System.out.println(age == 25);
        System.out.println(age < 18);



        boolean hasExperience = true;

        System.out.println(age >= 18 && hasExperience);
        System.out.println(age < 18 || hasExperience);
        System.out.println(!hasExperience);
    }


}
