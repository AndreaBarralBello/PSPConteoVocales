/**
 * Hilo que cuenta las vocales 'u' de un texto
 * HiloU
 */
public class HiloU extends Thread {

    // Atributos
    String texto;
    ContadorCompartido contador;

    // Constructor
    public HiloU(String texto, ContadorCompartido contador) {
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
            if (texto.charAt(i) == 'u') {
                contador.sumarVocales(1);
                encontradas++;
            }
        }

        System.out.println("[HILO U]: Encontré " + encontradas + " vocales 'u'");
    }
}