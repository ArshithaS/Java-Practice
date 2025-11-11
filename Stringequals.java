package training;

public class Stringequals {
	public static void main(String[] args) {
		String x="Java";
		String y="Java";
		System.out.println(x==y);
		System.out.println(x.equals(y));
String a=new String("Java");
String b=new String("java");
System.out.println(a==b);
String c=new String("Java");
System.out.println(a==c);
String practice="Computer Science";
System.out.println(practice.trim());
System.out.println(practice.substring(13));
System.out.println(practice.substring(3,11));
System.out.println(practice.charAt(2));
for(char h: practice.toCharArray()) {
	System.out.println(h);
}
System.out.println(practice.toUpperCase());
System.out.println(practice.toLowerCase());
	}
}