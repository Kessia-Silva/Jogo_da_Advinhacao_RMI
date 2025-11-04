
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ImplementsAdivinharNumero implements AdivinharNumero{

    List<String> Jogadores = new ArrayList<>();
    
    Random random = new Random();
    int numero = random.nextInt(100);
    
    @Override
    public void addJogador(String nome){
        Jogadores.add(nome);
    }

    @Override
    public String advinar(int palpite, String nome) {
        if(palpite < numero){
            return "Maior";
        }
        if(palpite > numero){
            return "Menor";
        }
        return nome+":" + "Acertou";
    }
    
}
