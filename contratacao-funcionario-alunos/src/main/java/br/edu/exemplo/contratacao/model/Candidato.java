package br.edu.exemplo.contratacao.model;

public class Candidato {

    private static int proximoId = 0;
    private final int id;
    private String nome;
    private int idade;

    public Candidato(String nome, int idade) {
        this.id = proximoId++;
        this.nome = nome;
        this.idade = idade;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getId() {
        return id;
    }
}
