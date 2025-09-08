import java.util.Scanner;

public class factorial {


    public static void printFactorial(int number){


        int factorial =1;
if (number == 0 ) 
{

    System.out.println("1");
    return;
}else if( number<0){
    System.out.println("Negative number factorial not possible");
    return;
}else{

 for (int i = number; i >=1; i--) {

 factorial *=i;
    
 }
 System.out.println(factorial);
return;    
}





    }
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

System.out.println(" Please enter the numbe whose fatorial you wanna find");

int num = sc.nextInt();


printFactorial(num);




    }
}
