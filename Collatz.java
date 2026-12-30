import java.util.Scanner;
class Collatz{
public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.print("enter the number: ");
int num=sc.nextInt();
while(num>1){
   System.out.println(num);
   if (num%2==0){
       num=num/2;
       }
   else{
       num=num*3+1; }
    }
  }
}