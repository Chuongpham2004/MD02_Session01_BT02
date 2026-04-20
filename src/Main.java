import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap vao so nguyen thu nhat: ");
        int firstNumber= Integer.parseInt(sc.nextLine());
        System.out.print("Nhap vao so nguyen thu hai: ");
        int secondNumber = Integer.parseInt(sc.nextLine());
        int sum = firstNumber + secondNumber;
        int subtraction = firstNumber - secondNumber;
        int multiplication = firstNumber * secondNumber;
        int division = firstNumber / secondNumber;
        int remainder = firstNumber % secondNumber;
        System.out.printf("Tong cua 2 so: %d\n", sum);
        System.out.printf("Hieu cua 2 so: %d\n", subtraction);
        System.out.printf("Tich cua 2 so: %d\n", multiplication);
        System.out.printf("Thuong cua 2 so: %d\n", division);
        System.out.printf("So du cua thuong 2 so: %d\n", remainder);
        sc.close();
    }
}