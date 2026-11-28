/**
 * Hilo que cuenta las vocales 'e' de un texto
 * HiloE
 */
public class HiloE extends Thread {

    // Atributos
    String texto;
    ContadorCompartido contador;

    // Constructor
    public HiloE(String texto, ContadorCompartido contador) {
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
            if (texto.charAt(i) == 'e') {
                contador.sumarVocales(1);
                encontradas++;
            }
        }

        System.out.println("[HILO E]: Encontré " + encontradas + " vocales 'e'");
    }
}