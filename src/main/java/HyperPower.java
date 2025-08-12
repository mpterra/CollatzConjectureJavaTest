import java.math.BigInteger;
import java.util.Scanner;

public class HyperPower {
	
    public static BigInteger geraNumeroGrande (){
        BigInteger base;
        BigInteger potencia;
        int power;
        
        Scanner reader = new Scanner(System.in);
        
        System.out.print("Digite uma base: ");
        base = reader.nextBigInteger();
        potencia = base;
        System.out.print("Digite um expoente: ");
        power = reader.nextInt();
        
        reader.close();
        
        
        for(int i=2; i<=power; i++){
            potencia = potencia.multiply(base);
        }
        
        return potencia;
    }
}
