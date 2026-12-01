import java.util.Scanner;
class Student{
String usn,name;
void accept(){
   Scanner sc=new Scanner(System.in);
   System.out.print("Enter USN:");
   usn = sc.nextLine();
   System.out.print("Enter Name:");
   name = sc.nextLine();
   }
    void display(){
        System.out.println("USN:"+usn);
        System.out.println("Name:"+name);
    }
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        s1.accept();
        s2.accept();
        s1.display();
        s2.display();
        System.out.println("-------------------");
        System.out.println("NAGSHETTY");
        System.out.println("1WN25CS141");
}}