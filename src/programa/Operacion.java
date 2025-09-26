package programa;
/**
 *
 * @author lleck
 */
import java.util.Scanner;
public class Operacion {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //Declaracion de variables
        double n1, n2, sum, avg;
        //creando el objeto lectura
        Scanner lectura=new Scanner(System.in);
        //entrada de datos
        System.out.print("Ingrese Numero 1: ");
        n1=lectura.nextDouble();
        System.out.print("Ingrese Numero 2: ");
        n2=lectura.nextDouble();
                
        //proceso de datos
        sum=n1+n2;
        avg=sum/2;
        //salida de datos
        System.out.println("La sumatoria es: " +sum);
        System.out.println("El promedio es: " +avg);
                
    }//fin del metodo
    
    }
