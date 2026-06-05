package model;

public class Doador extends Usuario {
    private String tipoDoador;

    public Doador (String nome,
                         String telefone,
                         String endereco,
                         String tipoDoador,
                         String email,
                         String senha) {
        super(nome, telefone, endereco, email, senha);
        this.tipoDoador = tipoDoador;
    }

    public Doador (int id,
                         String nome,
                         String telefone,
                         String endereco,
                         String tipoDoador,
                         String email,
                         String senha) {
        super(id, nome, telefone, endereco, email, senha);
        this.tipoDoador = tipoDoador;
    }

    public String getTipoDoador(){
        return tipoDoador;
    }
    public void setTipoDoador(String TipoDoador){
        this.tipoDoador = TipoDoador;
    }

    @Override
    public String toString() {
        return super.toString() + " | Tipo: " + tipoDoador;
    }
}
