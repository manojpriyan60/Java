public class q3
 {
    public static void main(String[] args) 
{

String s1="Hello";
String s2=new String("World");
String s3=s1+" "+s2;

System.out.println("concatenated: "+s3);
System.out.println("length: "+s3.length());
System.out.println("uppercase: "+s3.toUpperCase());
System.out.println("Contain'World'?"+s3.contains("wor"));


}
}