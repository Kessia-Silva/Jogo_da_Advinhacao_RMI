
import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AdivinharNumero extends Remote{

    String advinar(int palpite, String nome) throws RemoteException;
    public void addJogador(String nome) throws RemoteException;
    
}
