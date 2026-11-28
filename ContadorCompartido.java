/**
 * Clase que almacena el recurso compartido por todos los hilos
 * 
 */

public class ContadorCompartido {
    
    //Variable compartida por todos los hilos, donde se anota el total
    private int totalVocales;

    

    /**
     * Incrementa el contador total de vocales de manera sincronizada
     * @param cantidad Número de vocales encontradas por cada hilo
     */
    public  void sumarVocales (int cantidad){

        totalVocales += cantidad;
    }

    /**
     * Devuelve el total de vocales acumuladas 
     * @return Número total de vocales contadas
     */
    public int getTotalVocales() {
        return totalVocales;
    }

    
}
