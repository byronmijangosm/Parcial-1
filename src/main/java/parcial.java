import java.util.Scanner;

public class parcial {


    public static void mostrarTemperaturas(double[] temperaturas) {
        System.out.println("Temperaturas registradas:");
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        for (int i = 0; i < temperaturas.length; i++) {
            System.out.println(dias[i] + ": " + temperaturas[i] + " °C");
        }
    }


    public static double obtenerMaxima(double[] temperaturas) {
        double max = temperaturas[0];
        for (double t : temperaturas) {
            if (t > max) {
                max = t;
            }
        }
        return max;
    }


    public static void mostrarMaxima(double temperatura) {
        System.out.println("La temperatura máxima registrada es: " + temperatura + " °C");
    }


    public static void mostrarMaxima(double temperatura, String dia) {
        System.out.println("La temperatura máxima registrada fue de " + temperatura + " °C en " + dia);
    }


    public static double sumaRecursiva(double[] temperaturas, int indice) {
        if (indice == temperaturas.length) {
            return 0;
        }
        return temperaturas[indice] + sumaRecursiva(temperaturas, indice + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temperaturas = new double[7];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        boolean datosIngresados = false;
        int opcion;

        do {
            System.out.println("MENÚ DE OPCIONES:");
            System.out.println("1. Ingresar temperaturas");
            System.out.println("2. Mostrar todas las temperaturas");
            System.out.println("3. Mostrar temperatura máxima");
            System.out.println("4. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese las temperaturas para los 7 días de la semana:");
                    for (int i = 0; i < temperaturas.length; i++) {
                        System.out.print(dias[i] + ": ");
                        temperaturas[i] = sc.nextDouble();
                    }
                    datosIngresados = true;
                    break;

                case 2:
                    if (datosIngresados) {
                        mostrarTemperaturas(temperaturas);
                        System.out.println("Suma total (recursiva): " + sumaRecursiva(temperaturas, 0) + " °C");
                    } else {
                        System.out.println("Primero debes ingresar las temperaturas.");
                    }
                    break;

                case 3:
                    if (datosIngresados) {
                        double max = obtenerMaxima(temperaturas);
                        int indiceMax = 0;
                        for (int i = 0; i < temperaturas.length; i++) {
                            if (temperaturas[i] == max) {
                                indiceMax = i;
                                break;
                            }
                        }
                        mostrarMaxima(max);
                        mostrarMaxima(max, dias[indiceMax]);
                    } else {
                        System.out.println("Primero debes ingresar las temperaturas.");
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 4);

        sc.close();
    }
}
