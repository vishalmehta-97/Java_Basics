public class str_prac {
    public static void main(String[] args){
        // String
        String name="Vishal Mehta";

        String name1=new String("Vishal Mehta");

        System.out.println(name);
        System.out.println(name1);

        // One More thing to know

        String literalString1 ="abc";
        String literalString2 ="abc";

        String objectString1 =new String ("xyz");
        String objectString2 =new String ("xyz");  // This new String function assign these String different

        System.out.println(literalString1==literalString2);
        System.out.println(objectString1==objectString2);
    }
}
