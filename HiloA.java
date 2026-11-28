

public class HiloA  extends Thread{

    String text;
    ContadorCompartido contador;

    public HiloA(String text, ContadorCompartido contador) {

        this.text = text;
        this.contador = contador;
    }

    public int contarA (String text){

         int vocal = 0;

        for (int i = 0; i < text.length(); i++) {

            if(text.charAt(i)=='a'){
                vocal++;
            }
        }
       return vocal;
    }


    


 @Override
 public void run() {

    int encontradas = contarA(text);

    contador.sumarVocales(encontradas);

    System.out.println("[HILO A]: Encontré "+encontradas+ " vocales 'a'");
   
 }}
