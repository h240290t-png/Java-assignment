import java.util.Scanner;

public class Number2b{
    public static void main(String[] args) {
        Scanner keyboardin = new Scanner(System.in);

        System.out.print("Enter first number: ");

        int num1 = keyboardin.nextInt();
        int num2 = 0;

        try {
            int answer = num1/num2;
            System.out.println(answer);
            
        } catch (Exception e){
            System.out.println("DivisionByZeroException"+e);
        }

        
    }
}