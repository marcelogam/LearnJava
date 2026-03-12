import java.util.Scanner;

public class LeituraDadosTeclado {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        
        //Opcao I: Lendo uma linha inteira
        String nome = scan.nextLine();

        //Opcao II: Lendo um tipo especifico
        String primeiroNome = scan.next();
        int idade = scan.nextInt();
        double altura = scan.nextDouble();
    }
}