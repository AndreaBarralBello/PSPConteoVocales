public class HiloU extends Thread {
    String text;
    ContadorCompartido contador;

    public HiloU(String text, ContadorCompartido contador) {
        this.text = text;
        this.contador = contador;
    }

    public int contarU(String text) {
        int vocal = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'u') {
                vocal++;
            }
        }
        return vocal;
    }

    @Override
    public void run() {
        int encontradas = contarU(text);
        contador.sumarVocales(encontradas);
        System.out.println("[HILO U]: Encontré " + encontradas + " vocales 'u'");
    }
}