import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

import static java.lang.System.exit;
import static java.lang.System.setOut;

public class Slau {

    private ArrayList<ArrayList<Float>> matrixAll = new ArrayList<>();
    private ArrayList<ArrayList<Float>> matrixC = new ArrayList<>();
    private ArrayList<Float> matrixB = new ArrayList<>();
    private Integer size;
    private boolean controlFind = false;
    private boolean hardcontrol = false;
    private boolean isGoodSlau = false;
    private int accuracy = 500;
    private Integer input;
    private String path;

    public Slau(Integer input, String path) {
        this.input = input;
        this.path = path;
        getSlau();
        printSlau();
    }


    public void getSlau() {
        if (input == 1) {
            Scanner scannerIn = new Scanner(System.in);
            boolean control = true;
            while (control) {
                try {
                    System.out.print("Введите размер матрицы: ");
                    this.size = scannerIn.nextInt();
                    control = false;
                } catch (InputMismatchException e) {
                    System.out.println("Вы ввели не в том формате, или ввели не число!");
                    scannerIn.nextLine();
                }
            }
            System.out.println("Вводите матрицу: ");
            try {
                for (int i = 0; i < size; i++) {
                    String input1 = scannerIn.nextLine();

                    while (input1.trim().isEmpty()) {
                        input1 = scannerIn.nextLine();
                    }

                    String[] input = input1.trim().split(" ");
                    ArrayList<Float> now1 = new ArrayList<>();
                    ArrayList<Float> now2 = new ArrayList<>();

                    for (int j = 0; j < size; j++) {
                        now1.add(Float.parseFloat(input[j].replaceAll(",", ".")));
                        now2.add(Float.parseFloat(input[j].replaceAll(",", ".")));
                    }

                    now2.add(Float.parseFloat(input[size].replaceAll(",", ".")));
                    matrixAll.add(now2);
                    matrixC.add(now1);
                    matrixB.add(Float.parseFloat(input[size].replaceAll(",", ".")));
                }
            } catch (NumberFormatException e) {
                System.out.println("Вы ввели не число!");
            }
        } else if (input == 2) {

            boolean control = true;
            Scanner scannerIn = null;
            Scanner scanner = new Scanner(System.in);
            while (control) {
                try {
                    System.out.print("Введите путь до файла: ");
                    path = scanner.nextLine();
                    File file = new File(path);
                    scannerIn = new Scanner(file);
                    control = false;
                } catch (InputMismatchException e) {
                    System.out.println("Вы ввели ерунду, попробуйте ещё раз!");
                } catch (FileNotFoundException e) {
                    System.out.println("Проверьте путь, такого файла нет!");
                }
            }

            try {
                this.size = scannerIn.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Вы ввели не в том формате, или ввели не число!");
                exit(0);
            }
            try {

                for (int i = 0; i < size; i++) {
                    String input1 = scannerIn.nextLine();

                    while (input1.trim().isEmpty()) {
                        input1 = scannerIn.nextLine();
                    }

                    String[] input = input1.trim().split(" ");
                    ArrayList<Float> now1 = new ArrayList<>();
                    ArrayList<Float> now2 = new ArrayList<>();

                    for (int j = 0; j < size; j++) {
                        now1.add(Float.parseFloat(input[j].replaceAll(",", ".")));
                        now2.add(Float.parseFloat(input[j].replaceAll(",", ".")));
                    }

                    now2.add(Float.parseFloat(input[size].replaceAll(",", ".")));
                    matrixAll.add(now2);
                    matrixC.add(now1);
                    matrixB.add(Float.parseFloat(input[size].replaceAll(",", ".")));
                }
            } catch (NumberFormatException e) {
                System.out.println("В файле не число!");
            }

        }  else if (input == 3) {
            Scanner scannerIn = new Scanner(System.in);
            boolean control = true;
            while (control) {
                try {
                    System.out.print("Введите размер матрицы: ");
                    this.size = scannerIn.nextInt();
                    control = false;
                } catch (InputMismatchException e) {
                    System.out.println("Вы ввели не в том формате, или ввели не число!");
                    scannerIn.nextLine();
                }
            }

            for (int i = 0; i < size; i++) {
                ArrayList<Float> now1 = new ArrayList<>();
                ArrayList<Float> now2 = new ArrayList<>();
                Float summ = 0.0F;

                for (int j = 0; j < size; j++) {
                    if (j == i) {
                        now1.add(-1000000000F);
                        now2.add(-1000000000F);
                    } else {
                       Float a = getRandomNumber(-10.0F, 10.0F);
                       now1.add(a);
                       now2.add(a);
                       summ += a;
                    }

                }
                Float b = getRandomNumber(Math.abs(summ), summ * 2);
                now1.set(i, b);
                now2.set(i, b);
                Float c = getRandomNumber(-10F, 10F);

                now2.add(c);
                matrixAll.add(now2);
                matrixC.add(now1);
                matrixB.add(c);
            }
        }
    }

    private Float getRandomNumber(Float min, Float max) {
        Random random = new Random();
        return random.nextFloat(Math.abs(max)) + min;
    }

    public void printSlau() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size + 1; j++) {
                System.out.print(matrixAll.get(i).get(j) + " ");
            }
            System.out.println();
        }
    }

    public void slauPermutator() {
        boolean control = true;
        boolean strongControl = false;
        for (int i = 0; i < size; i++) {
            Float summ = 0.0F;
            for (int j = 0; j < size; j++) {
                if (i != j) {
                    summ += matrixC.get(i).get(j);
                }
            }
            if (Math.abs(summ) > Math.abs(matrixC.get(i).get(i))) {
                control = false;
            }
            if (Math.abs(summ) < Math.abs(matrixC.get(i).get(i))) {
                strongControl = true;
            }
        }
        if (control && strongControl) {
            System.out.println("Матрица уже диагонально преобладающая!");
            isGoodSlau = true;
        }
        else {
            diagPermutate();
        }
    }


    private ArrayList<Float> hardCalculate(int w, Integer size1, Integer[] someVariables) {
        ArrayList<Float> newMatrix = new ArrayList<>();
        Float globalSumm = 0.0F;
        Float controlNow = 0.0F;
        Float someB = 0.0F;
        for (int i = 0; i < size1; i++) {
            Float summ = 0.0F;
            for (int j = 0; j < size1; j++) {
                summ += matrixC.get(j).get(i) * someVariables[j];
            }
            if (i == w) {
                controlNow += summ;
                newMatrix.add(summ);
            } else {
                newMatrix.add(summ);
                globalSumm += Math.abs(summ);
            }
        }
        for (int i = 0; i < size1; i++) {
            someB += matrixB.get(i) * someVariables[i];
        }
        newMatrix.add(someB);
        if (Math.abs(controlNow) > Math.abs(globalSumm)) {
            //System.out.println("1" + Arrays.toString(someVariables));
            //System.out.println("1" + newMatrix.toString());

            newMatrix.add(-100000F);
        } else if (Math.abs(controlNow) == Math.abs(globalSumm)) {
            newMatrix.add(-100001F);
        } else {
            newMatrix.add(-100002F);
        }
        return newMatrix;


    }


    private void processAnswer(ArrayList<Float> answer1,
                               ArrayList<ArrayList<Float>> newMatrix,
                               ArrayList<Float> newMatrixB,
                               ArrayList<ArrayList<Float>> newMatrixC) {
        int lastIndex = answer1.size() - 1;
        float lastValue = answer1.get(lastIndex);

        if (lastValue == -100000F) {
            //System.out.println("2" + answer1.toString());
            answer1.remove(lastIndex);
            //System.out.println("2.3" + answer1.toString());
            newMatrix.add(new ArrayList<>(answer1));

            //System.out.println("2.5" + newMatrix.toString());


            int bIndex = answer1.size() - 1;
            newMatrixB.add(answer1.get(bIndex));
            //System.out.println("3" + answer1.get(bIndex).toString());

            //System.out.println("4" + answer1.toString());

            answer1.remove(bIndex);
            newMatrixC.add(new ArrayList<>(answer1));

            hardcontrol = true;
            controlFind = true;
        } else if (lastValue == -100001F) {
            answer1.remove(lastIndex);
            newMatrix.add(new ArrayList<>(answer1));

            int bIndex = answer1.size() - 1;
            newMatrixB.add(answer1.get(bIndex));

            answer1.remove(bIndex);
            newMatrixC.add(new ArrayList<>(answer1));
            controlFind = true;

        }
    }

    public ArrayList<Float> getMatrixB() {
        return matrixB;
    }

    public ArrayList<ArrayList<Float>> getMatrixC() {
        return matrixC;
    }

    public Integer getSize() {
        return size;
    }

    public boolean isGoodSlau() {
        return isGoodSlau;
    }

    public void diagPermutate() {
        ArrayList<ArrayList<Float>> newMatrix = new ArrayList<>();
        ArrayList<ArrayList<Float>> newMatrixC = new ArrayList<>();
        ArrayList<Float> newMatrixB = new ArrayList<>();
        hardcontrol = false;

        boolean[] controls = new boolean[20];
        for (int w = 0; w < size; w++) {
            Integer[] someVariables = new Integer[20];

            for (int a = -accuracy; a < accuracy; a++) {
                someVariables[0] = a;

                if (controlFind) {
                    controlFind = false;
                    break;
                }

                if (size == 1) {
                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                    if (controlFind) break;
                }

                if (size > 1) {
                    for (int b = -accuracy; b < accuracy; b++) {
                        someVariables[1] = b;

                        if (size == 2) {
                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                            if (controlFind) break;
                        }

                        if (size > 2) {
                            for (int c = -accuracy; c < accuracy; c++) {
                                someVariables[2] = c;

                                if (size == 3) {
                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                    if (controlFind) break;
                                }

                                if (size > 3) {
                                    for (int d = -accuracy; d < accuracy; d++) {
                                        someVariables[3] = d;

                                        if (size == 4) {
                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                            if (controlFind) break;
                                        }

                                        if (size > 4) {
                                            for (int e = -accuracy; e < accuracy; e++) {
                                                someVariables[4] = e;

                                                if (size == 5) {
                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                    if (controlFind) break;
                                                }

                                                if (size > 5) {
                                                    for (int f = -accuracy; f < accuracy; f++) {
                                                        someVariables[5] = f;

                                                        if (size == 6) {
                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                            if (controlFind) break;
                                                        }

                                                        if (size > 6) {
                                                            for (int g = -accuracy; g < accuracy; g++) {
                                                                someVariables[6] = g;

                                                                if (size == 7) {
                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                    if (controlFind) break;
                                                                }

                                                                if (size > 7) {

                                                                    for (int h = -accuracy; h < accuracy; h++) {
                                                                        someVariables[7] = h;

                                                                        if (size == 8) {
                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                            if (controlFind) break;
                                                                        }

                                                                        if (size > 8) {
                                                                            for (int i = -accuracy; i < accuracy; i++) {
                                                                                someVariables[8] = i;

                                                                                if (size == 9) {
                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                    if (controlFind) break;
                                                                                }

                                                                                if (size > 9) {
                                                                                    for (int j = -accuracy; j < accuracy; j++) {
                                                                                        someVariables[9] = j;

                                                                                        if (size == 10) {
                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                            if (controlFind) break;
                                                                                        }

                                                                                        if (size > 10) {
                                                                                            for (int k = -accuracy; k < accuracy; k++) {
                                                                                                someVariables[10] = k;

                                                                                                if (size == 11) {
                                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                    if (controlFind)
                                                                                                        break;
                                                                                                }

                                                                                                if (size > 11) {
                                                                                                    for (int l = -accuracy; l < accuracy; l++) {
                                                                                                        someVariables[11] = l;

                                                                                                        if (size == 12) {
                                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                            if (controlFind)
                                                                                                                break;
                                                                                                        }

                                                                                                        if (size > 12) {
                                                                                                            for (int m = -accuracy; m < accuracy; m++) {
                                                                                                                someVariables[12] = m;

                                                                                                                if (size == 13) {
                                                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                    if (controlFind)
                                                                                                                        break;
                                                                                                                }

                                                                                                                if (size > 13) {
                                                                                                                    for (int n = -accuracy; n < accuracy; n++) {
                                                                                                                        someVariables[13] = n;

                                                                                                                        if (size == 14) {
                                                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                            if (controlFind)
                                                                                                                                break;
                                                                                                                        }

                                                                                                                        if (size > 14) {

                                                                                                                            for (int o = -accuracy; o < accuracy; o++) {
                                                                                                                                someVariables[14] = o;

                                                                                                                                if (size == 15) {
                                                                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                    if (controlFind)
                                                                                                                                        break;
                                                                                                                                }

                                                                                                                                if (size > 15) {

                                                                                                                                    for (int p = -accuracy; p < accuracy; p++) {
                                                                                                                                        someVariables[15] = p;

                                                                                                                                        if (size == 16) {
                                                                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                            if (controlFind)
                                                                                                                                                break;
                                                                                                                                        }

                                                                                                                                        if (size > 16) {

                                                                                                                                            for (int q = -accuracy; q < accuracy; q++) {
                                                                                                                                                someVariables[16] = q;

                                                                                                                                                if (size == 17) {
                                                                                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                                    if (controlFind)
                                                                                                                                                        break;
                                                                                                                                                }

                                                                                                                                                if (size > 17) {

                                                                                                                                                    for (int r = -accuracy; r < accuracy; r++) {
                                                                                                                                                        someVariables[17] = r;

                                                                                                                                                        if (size == 18) {
                                                                                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                                            if (controlFind)
                                                                                                                                                                break;
                                                                                                                                                        }

                                                                                                                                                        if (size > 18) {

                                                                                                                                                            for (int s = -accuracy; s < accuracy; s++) {
                                                                                                                                                                someVariables[18] = s;

                                                                                                                                                                if (size == 19) {
                                                                                                                                                                    ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                                                    processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                                                    if (controlFind)
                                                                                                                                                                        break;
                                                                                                                                                                }

                                                                                                                                                                if (size > 19) {

                                                                                                                                                                    for (int t = -accuracy; t < accuracy; t++) {
                                                                                                                                                                        someVariables[19] = t;

                                                                                                                                                                        if (size == 20) {
                                                                                                                                                                            ArrayList<Float> answer1 = hardCalculate(w, size, someVariables);
                                                                                                                                                                            processAnswer(answer1, newMatrix, newMatrixB, newMatrixC);
                                                                                                                                                                            if (controlFind)
                                                                                                                                                                                break;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                if (controlFind)
                                                                                                                                                                    break;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                        if (controlFind)
                                                                                                                                                            break;
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                                if (controlFind)
                                                                                                                                                    break;
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                        if (controlFind)
                                                                                                                                            break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (controlFind)
                                                                                                                                    break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (controlFind)
                                                                                                                            break;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (controlFind)
                                                                                                                    break;
                                                                                                            }
                                                                                                        }
                                                                                                        if (controlFind)
                                                                                                            break;
                                                                                                    }
                                                                                                }
                                                                                                if (controlFind) break;
                                                                                            }
                                                                                        }
                                                                                        if (controlFind) break;
                                                                                    }
                                                                                }
                                                                                if (controlFind) break;
                                                                            }
                                                                        }
                                                                        if (controlFind) break;
                                                                    }
                                                                }
                                                                if (controlFind) break;
                                                            }
                                                        }
                                                        if (controlFind) break;
                                                    }
                                                }
                                                if (controlFind) break;
                                            }
                                        }
                                        if (controlFind) break;
                                    }
                                }
                                if (controlFind) break;
                            }
                        }
                        if (controlFind) break;
                    }
                }
                if (controlFind) break;
            }
            if (controlFind) {
                controls[w] = controlFind;
            }
            controlFind = false;
        }
        boolean newControl = true;
        for (int i = 0; i < size; i++) {
            if (!controls[i]) {
                newControl = false;
            }
        }
        System.out.println(Arrays.toString(controls));
        if (hardcontrol && newControl) {
            matrixB = newMatrixB;
            matrixC = newMatrixC;
            matrixAll = newMatrix;
            isGoodSlau = true;
        } else {
            System.out.println("Слау невозможно привести к диагонально-преобладающему виду, метод итераций не сходится!");
            isGoodSlau = false;
        }

    }

}
