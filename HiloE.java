

public class HiloE extends Thread {
    String text;
    ContadorCompartido contador;

    public HiloE(String text, ContadorCompartido contador) {
        this.text = text;
        this.contador = contador;
    }

    public int contarE(String text) {
        int vocal = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == 'e') {
                vocal++;
            }
        }
        return vocal;
    }

    @Override
    public void run() {
        int encontradas = contarE(text);
        contador.sumarVocales(encontradas);
        System.out.println("[HILO E]: Encontré " + encontradas + " vocales 'e'");
    }
}