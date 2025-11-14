package day22;

public class InternExample{  
public static void main(String args[]){  
String s1=new String("hello");  
String s2="he";  
String s3=s1.intern(); 
String s4=new String(s2.intern()); 
System.out.println(s4);//false because reference variables are pointing to different instance  
System.out.println(s2==s3);//true because reference variables are pointing to same instance  
}}  


