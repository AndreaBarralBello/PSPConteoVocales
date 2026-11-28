/**
 * Hilo que cuenta las vocales 'o' de un texto
 * HiloO
 */
public class HiloO extends Thread {

    // Atributos
    String texto;
    ContadorCompartido contador;

    // Constructor
    public HiloO(String texto, ContadorCompartido contador) {
        this.texto = texto;
        this.contador = contador;
    }

    /**
     * Método que se ejecuta al iniciar el hilo
     */
    @Override
    public void run() {

        int encontradas = 0;

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) == 'o') {
                contador.sumarVocales(1);
                encontradas++;
            }
        }

        System.out.println("[HILO O]: Encontré " + encontradas + " vocales 'o'");
    }
}