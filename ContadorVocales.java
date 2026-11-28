
import java.util.Scanner;

/**
 * Clase principal que gestiona el programa
 * ContadorVocales
 */
public class ContadorVocales {

    public static void main(String[] args) {

        // Pedir texto por consola
        String texto = pedirTexto();
        // Instancio el contador compartido
        ContadorCompartido contador = new ContadorCompartido();

        // Inicio el tiempo para la ejecución concurrente
        long inicioConcurrente = System.nanoTime();

        // Instancio los hilos
        HiloA ha = new HiloA(texto, contador);
        HiloE he = new HiloE(texto, contador);
        HiloI hi = new HiloI(texto, contador);
        HiloO ho = new HiloO(texto, contador);
        HiloU hu = new HiloU(texto, contador);

        // Inicializo los hilos
        ha.start();
        he.start();
        hi.start();
        ho.start();
        hu.start();

        // Main espera a que los hilos terminen de ejecutarse
        try {
            ha.join();
            he.join();
            hi.join();
            ho.join();
            hu.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Fin ejecución concurrente
        long finConcurrente = System.nanoTime();

        // Cálculo del tiempo total ejecución concurrente
        long tiempoConcurrente = finConcurrente - inicioConcurrente;

        System.out.println("\n -> El contador CONCURRENTE calculó " + contador.getTotalVocales()+ " vocales");

        // Inicio tiempo ejecución secuencial
        long inicioSecuencial = System.nanoTime();

        contadorSecuencial(texto);

        // Fin ejecución secuencial
        long finSecuencial = System.nanoTime();

        // Cálculo tiempo total ejecución secuencial
        long tiempoSecuencial = finSecuencial - finSecuencial;

        System.out.println("\n TIEMPO CONCURRENTE " + tiempoConcurrente);

        System.out.println(" TIEMPO SECUENCIAL: " + tiempoSecuencial);

    }

    /**
     * Ejecuta el programa de manera secuencial (sin hilos)
     * 
     * @param texto
     */
    public static void contadorSecuencial(String texto) {
        int cantidad = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == 'a' ||
                    texto.charAt(i) == 'e' ||
                    texto.charAt(i) == 'i' ||
                    texto.charAt(i) == 'o' ||
                    texto.charAt(i) == 'u')

                cantidad++;
        }
        System.out.println("\n -> El contador SECUENCIAL calculó " + cantidad + " vocales");
    }

    /**
     * Pide al usuario que introduza el texto por consola
     * 
     * @return texto introducido por el usuario
     */
    public static String pedirTexto() {

        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el texto para contar sus vocales ");
        String texto = teclado.nextLine();

        // El texto tiene que tener al menos 500 caracteres
        if (texto.length() < 500) {

            System.out.println("\nEl texto tiene menos de 500 caracteres, " +
                    "introduce un texto más extenso para poder comprobar la concurrencia");
        }
        return texto;
    }

}
