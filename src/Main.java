import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Integer number = null;
        Integer number1 = null;
        String path = "";

        Slau slau = null;
        boolean control = true;
        while (control) {
            try {
                System.out.print("Если хотите ввести с клавиатуры введите 1, если из файла - 2, рандомная генерация - 3: ");
                number = scanner.nextInt();
                control = false;
            } catch (InputMismatchException e) {
                System.out.println("Вы ввели не в том формате, или ввели не число!");
                scanner.nextLine();
            }
        }
        if ((number != null) && (number == 1)) {
            slau = new Slau(number, "");
        } else if ((number != null) && (number == 2)) {
            slau = new Slau(number, path);
        } else if ((number != null) && (number == 3)) {
            slau = new Slau(number, "");

    } else {
            System.out.println("Такой команды нет, попробуйте ещё раз!");
        }
        System.out.println("Преобразование к диагональному виду...");

        slau.slauPermutator();
        System.out.println("-------------------------------------------");
        slau.printSlau();
        SlauSolver slauSolver = new SlauSolver(slau);
        slauSolver.getEps();
        slauSolver.iterationSolver();
    }
}