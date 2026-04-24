/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.trabalho_final_algotimos_estuturas_dados;

/**
 *
 * @author Leonardo Booz
 */

public class ListaEncadeada<T> {
    private NoLista<T> primeiro;

    public ListaEncadeada() {
        this.primeiro = null;
    }

    public NoLista<T> getPrimeiro() {
        return primeiro;
    }

    public void inserir(T valor) {
        NoLista<T> novo = new NoLista<>();
        novo.setInfo(valor);
        novo.setProximo(primeiro);
        primeiro = novo;
    }

    public boolean estaVazia() {
        return primeiro == null;
    }

    public NoLista<T> buscar(T valor) {
        NoLista<T> atual = primeiro;
        while (atual != null) {
            if (atual.getInfo().equals(valor)) {
                return atual;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    public void retirar(T valor) {
        NoLista<T> anterior = null;
        NoLista<T> atual = primeiro;

        while (atual != null && !atual.getInfo().equals(valor)) {
            anterior = atual;
            atual = atual.getProximo();
        }

        if (atual != null) { // Encontrou o valor
            if (anterior == null) {
                primeiro = atual.getProximo(); // remove o primeiro nó
            } else {
                anterior.setProximo(atual.getProximo());
            }
        }
    }

    public int obterComprimento() {
        int contador = 0;
        NoLista<T> atual = primeiro;
        while (atual != null) {
            contador++;
            atual = atual.getProximo();
        }
        return contador;
    }

    public NoLista<T> obterNo(int idx) {
        if (idx < 0) {
            throw new IndexOutOfBoundsException("Índice negativo: " + idx);
        }

        NoLista<T> atual = primeiro;
        int contador = 0;

        while (atual != null) {
            if (contador == idx) {
                return atual;
            }
            contador++;
            atual = atual.getProximo();
        }

        throw new IndexOutOfBoundsException("Índice fora do limite: " + idx);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        NoLista<T> atual = primeiro;

        while (atual != null) {
            sb.append(atual.getInfo());
            atual = atual.getProximo();
            if (atual != null) sb.append(", ");
        }

        return sb.toString();
    }
}
