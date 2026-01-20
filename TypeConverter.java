public class TypeConverter {
    public static void main(String[] args){
        int number1 =10;
        double number2 =number1;
        double num3=12.33;
        int num4=(int)num3;   // we can do this in double to int , so we hava to first tell the compiler that we want to convert this into int (but we'll lose the digits after decimal)

        System.out.println(number2);
        System.out.println(num4);
    }
}
