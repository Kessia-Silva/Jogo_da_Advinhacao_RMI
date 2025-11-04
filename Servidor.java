
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class Servidor {
    public static void main(String[] args) {
        try {
            ImplementsAdivinharNumero server = new ImplementsAdivinharNumero();
            AdivinharNumero stub = (AdivinharNumero) UnicastRemoteObject.exportObject(server,0);
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("AdivinharNumero", stub);
            System.out.println("Servidor Pronto");
            
        } catch (Exception e) {
            System.err.println("Erro: "+ e.toString());
            e.printStackTrace();
        }

    }
    
}
