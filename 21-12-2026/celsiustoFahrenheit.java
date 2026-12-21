
import java.util.Scanner;

public class  celsiustoFahrenheit{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Temperature in Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;

        if (celsius >= 37.5) {
            System.out.println("Status : Fever Alert");
        }
        else {
            System.out.println("Status : Normal Reading");
        }

        System.out.println("Celsius : " + celsius + " C");
        System.out.println("Fahrenheit : " + fahrenheit + " F");

        sc.close();
    }
}
