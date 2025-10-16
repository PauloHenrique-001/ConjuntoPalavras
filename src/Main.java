public class Main {
    public static void main(String[] args) {
        ConjuntoPalavrasUnicas conjuntoPalavrasUnicas = new ConjuntoPalavrasUnicas();

        conjuntoPalavrasUnicas.adicionarPalavra("Gato");
        conjuntoPalavrasUnicas.adicionarPalavra("Cachorro");
        conjuntoPalavrasUnicas.adicionarPalavra("Gato");
        conjuntoPalavrasUnicas.adicionarPalavra("Rato");
        conjuntoPalavrasUnicas.adicionarPalavra("Humano");
        conjuntoPalavrasUnicas.adicionarPalavra("Cachorro");
        conjuntoPalavrasUnicas.adicionarPalavra("Baleia");

        conjuntoPalavrasUnicas.exibirPalavrasUnicas();
        System.out.println(conjuntoPalavrasUnicas.verificarPalavra("Rato"));
        conjuntoPalavrasUnicas.removerPalavra("Rato");
        System.out.println(conjuntoPalavrasUnicas.verificarPalavra("Rato"));
        System.out.println(conjuntoPalavrasUnicas.verificarPalavra("Gato"));
        conjuntoPalavrasUnicas.exibirPalavrasUnicas();
    }
}
