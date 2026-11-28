public class ContadorCompartido {
    
    //variable compartida por todos los hilos
    private int totalVocales;

    

    //método sincronizado, solo lo ejecuta un hilo a la vez
    public synchronized void sumarVocales (int cantidad){

        totalVocales += cantidad;
    }

    public int getTotalVocales() {
        return totalVocales;
    }

    
}
