import java.util.Scanner;

public class MatrizX {
    public static void main(String args[]) {

        Scanner ingreso = new Scanner(System.in);

        int arreglo[][][] = new int[3][3][3];
        int max[] = new int[4];
        int min[] = new int[4];
        int promedio[] = new int[4];


        for (int x = 0; x < arreglo.length; x++) {
            for (int y = 0; y < arreglo[x].length; y++) {
                for (int z = 0; z < arreglo[x][y].length; z++) {
                    System.out.println("Ingrese la pos en X=" + x + " Y=" + y + " Z=" + z);
                    arreglo[x][y][z] = ingreso.nextInt();
                }
            }
        }

        min[0] = arreglo[0][0][0];
	max[0] = arreglo[0][0][0];

	min[1] = arreglo[2][0][0];
	max[1] = arreglo[2][0][0];

	min[2] = arreglo[0][2][0];
	max[2] = arreglo[0][2][0];

	min[3] = arreglo[2][2][0];
	max[3] = arreglo[2][2][0];

        for (int x = 0; x < arreglo.length; x++) {
            for (int y = 0; y < arreglo[x].length; y++) {
                for (int z = 0; z < arreglo[x][y].length; z++) {

                    // Diagonal principal
                    if (x == y && y == z) {
                        if (max[0] < arreglo[x][y][z])
                            max[0] = arreglo[x][y][z];
                        if (min[0] > arreglo[x][y][z])
                            min[0] = arreglo[x][y][z];
                        promedio[0] += arreglo[x][y][z];
                    }

                    // Diagonal secundaria (YZ)
                    if (y == z && x + y == 2) {
                        if (max[1] < arreglo[x][y][z])
                            max[1] = arreglo[x][y][z];
                        if (min[1] > arreglo[x][y][z])
                            min[1] = arreglo[x][y][z];
                        promedio[1] += arreglo[x][y][z];
                    }

                    // Diagonal secundaria (XZ)
                    if (x == z && x + y == 2) {
                        if (max[2] < arreglo[x][y][z])
                            max[2] = arreglo[x][y][z];
                        if (min[2] > arreglo[x][y][z])
                            min[2] = arreglo[x][y][z];
                        promedio[2] += arreglo[x][y][z];
                    }

                    // Diagonal secundaria (XY)
                    if (x == y && x + z == 2) {
                        if (max[3] < arreglo[x][y][z])
                            max[3] = arreglo[x][y][z];
                        if (min[3] > arreglo[x][y][z])
                            min[3] = arreglo[x][y][z];
                        promedio[3] += arreglo[x][y][z];
                    }
                }
            }
        }


        for (int i = 0; i < 4; i++) {
            promedio[i] = promedio[i] / 3;
        }


        for (int i = 0; i < 4; i++) {
            System.out.println("Para la diagonal " + i +
                    " -> Max: " + max[i] +
                    " Min: " + min[i] +
                    " Promedio: " + promedio[i]);
        }

        ingreso.close();
    }
}
