import java.util.HashSet;
import java.util.Set;

public class ConjuntoPalavrasUnicas {

    private static Set<String> stringSet;

    public ConjuntoPalavrasUnicas() {
        stringSet = new HashSet<String>();
    }

    public void adicionarPalavra(String palavra){
        stringSet.add(palavra);
    }

    public void removerPalavra(String palavra){
        stringSet.remove(palavra);
    }

    public boolean verificarPalavra(String palavra){
        return stringSet.contains(palavra);
    }

    public void exibirPalavrasUnicas(){
        System.out.println(stringSet);
    }
}
