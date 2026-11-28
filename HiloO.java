public class HiloO extends Thread {
    String text;
    ContadorCompartido contador;

    public HiloO(String text, ContadorCompartido contador) {
        this.text = text;
        this.contador = contador;
    }

    public int contarO(String text) {
        int vocal = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'o') {
                vocal++;
            }
        }
        return vocal;
    }

    @Override
    public void run() {
        int encontradas = contarO(text);
        contador.sumarVocales(encontradas);
        System.out.println("[HILO O]: Encontré " + encontradas + " vocales 'o'");
    }
}