package project.trabalho_final_algotimos_estuturas_dados;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.regex.*;

public class Interpretador {
    private String caminhoArquivo;
    private String feedback;
    private ListaEncadeada<TagContagem> listaTags;

    public Interpretador(String caminhoArquivo) {
        this.caminhoArquivo = caminhoArquivo;
        this.listaTags = new ListaEncadeada<>();
    }

    public void processar() {
        String conteudo;
        try {
            conteudo = Files.readString(Paths.get(caminhoArquivo));
        } catch (IOException e) {
            feedback = "Erro ao ler arquivo: " + e.getMessage();
            return;
        }

        conteudo = conteudo.toLowerCase();
        PilhaVetor<Tag> pilha = new PilhaVetor<>(200);

        Pattern padrao = Pattern.compile("<[^>]+>");
        Matcher matcher = padrao.matcher(conteudo);

        while (matcher.find()) {
            String textoTag = matcher.group();

            Tag tag = new Tag(textoTag);

            contarTag(tag.getTag());

            if (tag.eTagSingleton()) continue;

            if (!tag.eTagFinal()) {
                pilha.push(tag);
            } else {
                if (pilha.estaVazia()) {
                    feedback = "Erro: tag final inesperada " + tag.getTag();
                    return;
                }

                Tag topo = pilha.pop();
                if (!topo.compara(tag)) {
                    feedback = "Erro: esperava </" + topo.getTag() + "> mas encontrou </" + tag.getTag() + ">";
                    return;
                }
            }
        }

        if (!pilha.estaVazia()) {
            StringBuilder faltando = new StringBuilder("Erro: faltam tags finais para:\n");
            while (!pilha.estaVazia()) {
                Tag t = pilha.pop();
                faltando.append("- ").append(t.getTag()).append("\n");
            }
            feedback = faltando.toString();
        } else {
            feedback = "HTML bem formatado!";
        }
    }

    private void contarTag(String nome) {
        NoLista<TagContagem> no = listaTags.getPrimeiro();
        while (no != null) {
            if (no.getInfo().getNome().equalsIgnoreCase(nome)) {
                no.getInfo().incrementar();
                return;
            }
            no = no.getProximo();
        }
        listaTags.inserir(new TagContagem(nome));
    }

    public String getFeedback() {
        return feedback;
    }

    public TagContagem[] getTags() {
        int tamanho = listaTags.obterComprimento();
        TagContagem[] vetor = new TagContagem[tamanho];

        NoLista<TagContagem> no = listaTags.getPrimeiro();
        int idx = 0;
        while (no != null) {
            vetor[idx++] = no.getInfo();
            no = no.getProximo();
        }

        OrdenacaoMergeSort<TagContagem> sort = new OrdenacaoMergeSort<>();
        sort.setInfo(vetor);
        sort.ordenar();

        for (int i = 0; i < vetor.length / 2; i++) {
            TagContagem temp = vetor[i];
            vetor[i] = vetor[vetor.length - 1 - i];
            vetor[vetor.length - 1 - i] = temp;
        }

        return vetor;
    }
}