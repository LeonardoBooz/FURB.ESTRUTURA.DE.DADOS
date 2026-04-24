package project.trabalho_final_algotimos_estuturas_dados;

public class TagContagem implements Comparable<TagContagem> {
    private String nome;    private int quantidade;

    public TagContagem(String nome) {
        this.nome = nome;
        this.quantidade = 1;
    }

    public void incrementar() {
        this.quantidade++;
    }

    public String getNome() {
        return nome;
    }

    public int getQuantidade() {
        return quantidade;
    }

    @Override
    public int compareTo(TagContagem outra) {
        return Integer.compare(this.quantidade, outra.quantidade);
    }
}