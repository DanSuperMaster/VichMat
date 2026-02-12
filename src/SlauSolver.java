import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SlauSolver {
    private Slau slau;
    Scanner scanner = new Scanner(System.in);
    private Float eps;
    

    public SlauSolver(Slau slau) {
        this.slau = slau;
    }

    public void getEps() {
        System.out.print("Введите точность: ");
        try {
            String input = scanner.nextLine();
            eps = Float.parseFloat(input.trim());
        } catch (InputMismatchException e) {
            System.out.println("Вы ввели не в том формате, или ввели не число!");
        }
    }

    public void iterationSolver() {
        int n = 0;
        if (slau.isGoodSlau()) {
            ArrayList<ArrayList<Float>> newMatrixC = new ArrayList<>();
            ArrayList<Float> newMatrixB = new ArrayList<>();
            for (int i = 0; i < slau.getSize(); i++) {
                ArrayList<Float> dropMatrix = new ArrayList<>();
                for (int j = 0; j < slau.getSize(); j++) {
                    if (i == j) {
                        dropMatrix.add(0.0F);
                    } else {
                        dropMatrix.add(-slau.getMatrixC().get(i).get(j) / slau.getMatrixC().get(i).get(i));
                    }
                }
                newMatrixC.add(dropMatrix);
                newMatrixB.add(slau.getMatrixB().get(i) / slau.getMatrixC().get(i).get(i));
            }

            ArrayList<Float> someVariables = newMatrixB;
            float delta = 100000000000.0F;
            while (delta > eps) {
                n += 1;
                ArrayList<Float> newSomeVariables = new ArrayList<>();
                for (int i = 0; i < slau.getSize(); i++) {
                    float newSumm = 0.0F;
                    for (int j = 0; j < slau.getSize(); j++) {
                        newSumm += someVariables.get(j) * newMatrixC.get(i).get(j);
                    }
                    newSumm += newMatrixB.get(i);
                    newSomeVariables.add(newSumm);
                }
                float maxDistance = 0;
                //System.out.println("Вектор погрешностей: ");
                for (int i = 0; i < slau.getSize(); i++) {
                    float a = newSomeVariables.get(i) - someVariables.get(i);
                    //System.out.print(a + " ");
                    if (Math.abs(a) > maxDistance) {
                        maxDistance = Math.abs(a);
                    }
                }
                //System.out.println();
                someVariables = new ArrayList<>(newSomeVariables);
                delta = maxDistance;
            }
            System.out.println("Результирующий вектор:");
            for (int i = 0; i < someVariables.size(); i++) {
                System.out.print(someVariables.get(i) + " ");
            }
            System.out.println();
            System.out.println("Число итераций: " + n);
        } else {
            System.out.println("Почему-то я ничего не должен делать, но в прошлых годах должен был ограничить число итераций");
        }
    }



}
