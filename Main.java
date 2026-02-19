import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        double num = in.nextDouble();
        long redondeado = Math.round(num);

        System.out.println(redondeado);
    }
}
