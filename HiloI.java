public class HiloI extends Thread {
    String text;
    ContadorCompartido contador;

    public HiloI(String text, ContadorCompartido contador) {
        this.text = text;
        this.contador = contador;
    }

    public int contarI(String text) {
        int vocal = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'i') {
                vocal++;
            }
        }
        return vocal;
    }

    @Override
    public void run() {
        int encontradas = contarI(text);
        contador.sumarVocales(encontradas);
        System.out.println("[HILO I]: Encontré " + encontradas + " vocales 'i'");
    }
}
