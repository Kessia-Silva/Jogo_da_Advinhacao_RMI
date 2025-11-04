
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Cliente{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            Registry registry = LocateRegistry.getRegistry("localhost");
            AdivinharNumero stub = (AdivinharNumero) registry.lookup("AdivinharNumero");
            System.out.println("Digite o seu nome: ");
            String nome = scanner.nextLine();
          
            do { 
                System.out.println("Digite um número entre 0 e 100");
                int palpite = scanner.nextInt();
                String resposta = stub.advinar(palpite, nome);
                System.out.println(resposta);
                if(resposta.equalsIgnoreCase("Acertou")){
                    break;
                }
                
            } while (true);
            
        } catch (Exception e) {
        }

    }
}