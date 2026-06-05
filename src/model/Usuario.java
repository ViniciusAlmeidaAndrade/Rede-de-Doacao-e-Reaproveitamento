package model;

public class Usuario {
    private static int contadorId = 1;
    private int id;
    private String nome;
    private String telefone;
    private String endereco;
    private String email;
    private String senha;

    public Usuario(String nome,
                   String telefone,
                   String endereco,
                   String email,
                   String senha) {

        this.id = contadorId++;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.email = email;
        this.senha = senha;
    }

    public Usuario(int id,
                   String nome,
                   String telefone,
                   String endereco,
                   String email,
                   String senha) {

        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.email = email;
        this.senha = senha;

        if (id >= contadorId) {
            contadorId = id + 1;
        }
    }

    public int getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }
    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }
    public void setSenha(String senha) {
        this.senha = senha;
    }

    @Override
    public String toString() {
        return "[ID: " + id + "] " + nome + " | Tel: " + telefone + " | Email: " + email + " | Endereço: " + endereco;
    }
}
