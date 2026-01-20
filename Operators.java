public class Operators {
    public static void main(String[] args){
        int number1=19;
        int number2=24;
        double number3=9;
        double number4=4;
        int number5=100;

        number5+=10;
         // Arithmetic Operators
        System.out.println(number1+number2);
        System.out.println(number1-number2);
        System.out.println(number1*number2);
        System.out.println(number2/number1);
        System.out.println(number1%number2);
        System.out.println(number3/number4);
        System.out.println(number3%number4);

        // Assignment Operators
        System.out.println(number5);

        // Relational Operators
        System.out.println(number3==number4);
        System.out.println(number3!=number4);
        System.out.println(number3>number4);
        System.out.println(number3<number4);
        System.out.println(number1<=number2);  // No.2 is greater "or" equal to No.2

        // Logical Operator( And & Or)
        int age=25;
        // No we have to Select the age which is in btw 18 and 40 so we do this in java

        System.out.println(age>=18 && age<=40); // And

        boolean isStudent=true;
        boolean isLibraryMember=false;
        System.out.println(isStudent || isLibraryMember); //Or

        System.out.println(!isStudent);  // Not

        // Unary Operator

        int score=0;
        int turn=10;
        System.out.println(score);
        score++;
        turn--;
        System.out.println(score);
        System.out.println(turn);
        System.out.println(score++);
        System.out.println(score);
        System.out.println(++score);

    }
}
