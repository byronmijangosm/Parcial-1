import java.util.Scanner;

public class escalera {


    public static void imprimirAscendente(int n) {
        for (int i = 1; i <= n; i++) {
        }
    }

    public static void imprimirDescendente(int n) {
        for (int i = n - 1; i >= 1; i--) {
            imprimirLinea(i);
        }
    }

    public static void imprimirDescendenteRecursivo(int n) {
        if (n <= 1) {
            return;
        }
        imprimirLinea(n - 1);
        imprimirDescendenteRecursivo(n - 1);
    }

    public static void imprimirLinea(int nivel) {
        for (int i = 1; i <= nivel; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void imprimirLinea(int nivel, char simbolo) {
        for (int i = 1; i <= nivel; i++) {
            System.out.print(simbolo + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el número de niveles: ");
        int n = sc.nextInt();

        if (n < 1) {
            System.out.println("Error: el número debe ser mayor o igual a 1.");
        } else {
            // Escalera ascendente
            imprimirAscendente(n);

            // Escalera descendente (puedes elegir entre bucle o recursivo)
            // imprimirDescendente(n); // con bucle
            imprimirDescendenteRecursivo(n); // recursiva
        }

        sc.close();
    }
}
