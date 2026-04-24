/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project.trabalho_final_algotimos_estuturas_dados;

/**
 *
 * @author Leonardo Booz
 * @param <T>
 */

public class PilhaVetor<T> implements Pilha<T>{
    private Object[] info;  
    private int limite;      
    private int tamanho;    

    public PilhaVetor(int limite) {
        if (limite <= 0)
            throw new IllegalArgumentException("O limite deve ser maior que zero.");
        this.limite = limite;
        this.info = new Object[limite];
        this.tamanho = 0;
    }

    @Override
    public void push(T info) {
        if (tamanho == limite)
            throw new RuntimeException("Pilha cheia!");
        this.info[tamanho] = info;
        tamanho++;
    }

    @Override
    public T pop() {
        if (estaVazia())
            throw new RuntimeException("Pilha vazia!");
        tamanho--;
        T valor = (T) info[tamanho];
        info[tamanho] = null;
        return valor;
    }

    @Override
    public T peek() {
        if (estaVazia())
            throw new RuntimeException("Pilha vazia!");
        return (T) info[tamanho - 1];
    }

    @Override
    public boolean estaVazia() {
        return tamanho == 0;
    }

    @Override
    public void liberar() {
        for (int i = 0; i < tamanho; i++)
            info[i] = null;
        tamanho = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < tamanho; i++) {
            sb.append(info[i]);
            if (i < tamanho - 1)
                sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public void concatenar(PilhaVetor<T> p) {
        PilhaVetor<T> aux = new PilhaVetor<>(p.limite);
        while (!p.estaVazia()) {
            aux.push(p.pop());
        }

        while (!aux.estaVazia()) {
            T elemento = aux.pop();
            this.push(elemento);
            p.push(elemento); 
        }
    }
}
