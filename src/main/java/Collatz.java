import java.math.BigInteger;

public class Collatz {
    public static void main (String args[]){
        
        BigInteger numero;
        BigInteger interactions = BigInteger.valueOf(0);
        BigInteger maisalto = BigInteger.valueOf(1);
        
        final BigInteger zero = BigInteger.valueOf(0);
        final BigInteger um = BigInteger.valueOf(1);
        final BigInteger dois = BigInteger.valueOf(2);
        final BigInteger tres = BigInteger.valueOf(3);
        
        numero = HyperPower.geraNumeroGrande();
        
        long startDoTime = System.currentTimeMillis();
        
        do {
            if(numero.remainder(dois).equals(zero)){
                numero = numero.divide(dois);
                System.out.println(numero);
            } else {
                numero = numero.multiply(tres);
                numero = numero.add(um);
                System.out.println(numero);
            }
            
            if(numero.compareTo(maisalto) == 1){
                maisalto = numero;
            }
            interactions = interactions.add(um);

        } while (numero.compareTo(um)!=0);
        
        long endDoTime = System.currentTimeMillis();
        long elapsedTime = endDoTime - startDoTime;
        
        System.out.println("\nTotal de interacoes = " + interactions);
        System.out.println("O tempo gasto para processar foi de: " + elapsedTime + " milisegundos");
        System.out.println("O numero mais alto foi: " + maisalto);
        
    }
}
