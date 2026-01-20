public class StrMethod1 {
    public static void main(String[] args) {
        String name = "Vishal Mehta"; // %s
        String country = "India";
        int age = 21 ;  // %d
        String company = "Microsoft";    // %
        double gpa= 3.8;     // %f
        char percentage ='%';       // %c
        boolean amItellingYTHeTruth=true;   // %b
        System.out.println("Hello , I am "+ name + " and i'm "+ age + " years old");   // instead of doing all these things we can do this (next step)
        String formattedString = String.format("My Name is %s. I am from %s and i am %d old. I Work for %s and my gpa is %f , i use to attempted 100%c of my university classes on my collage days. These are all %b Claims", name, country , age , company, gpa, percentage, amItellingYTHeTruth);
        System.out.println(formattedString);
    }
}
