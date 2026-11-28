
import java.util.Scanner;

public class ContadorVocales {

    public static void main(String[] args) {

        //pedir texto por consola
        String texto = pedirTexto();
        //instancio el contador compartido
        ContadorCompartido contador = new ContadorCompartido();

        //Instancio los hilos
        HiloA ha = new HiloA(texto, contador);
        HiloE he = new HiloE(texto, contador);
        HiloI hi = new HiloI(texto, contador);
        HiloO ho = new HiloO(texto, contador);
        HiloU hu = new HiloU(texto, contador);

        //Inicializo los hilos
        ha.start();
        he.start();
        hi.start();
        ho.start();
        hu.start();

        //Main espera a que los hilos terminen de ejecutarse
           try {
            ha.join();
            he.join();
            hi.join();
            ho.join();
            hu.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n\t TOTAL DE VOCALES ENCONTRADAS: "+contador.getTotalVocales());
    
        
    }

    public static String pedirTexto() {

        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el texto para contar sus vocales ");
        String texto = teclado.nextLine();

        //El texto tiene que tener al menos 500 caracteres
        if(texto.length() <500){

            System.out.println("El texto tiene menos de 500 caracteres, "+
            "introduce un texto más extenso para poder comprobar la concurrencia");
        }
        return texto;
    }

}
