package model;

public class DoacaoEfetivada {
    private static int contadorId = 1;

    private int id;
    private ItemDoacao itemDoacao;
    private int quantidadeEntregue;
    private Doador doador;
    private Beneficiario beneficiario;
    private String dataEntrega;

    public DoacaoEfetivada (
                   ItemDoacao itemDoacao,
                   int quantidadeEntregue,
                   Doador doador,
                   Beneficiario beneficiario,
                   String dataEntrega) {
        this.id = contadorId++;
        this.itemDoacao = itemDoacao;
        this.quantidadeEntregue = quantidadeEntregue;
        this.doador = doador;
        this.beneficiario = beneficiario;
        this.dataEntrega = dataEntrega;
    }

    public DoacaoEfetivada (
                   int id,
                   ItemDoacao itemDoacao,
                   int quantidadeEntregue,
                   Doador doador,
                   Beneficiario beneficiario,
                   String dataEntrega) {
        this.id = id;
        this.itemDoacao = itemDoacao;
        this.quantidadeEntregue = quantidadeEntregue;
        this.doador = doador;
        this.beneficiario = beneficiario;
        this.dataEntrega = dataEntrega;

        if (id >= contadorId) {
            contadorId = id + 1;
        }
    }

    public int getId(){
        return id;
    }

    public ItemDoacao getItemDoacao(){
        return itemDoacao;
    }

    public int getQuantidadeEntregue(){
        return quantidadeEntregue;
    }

    public Doador getDoador(){
        return doador;
    }

    public Beneficiario getBeneficiario() {
        return beneficiario;
    }

    public String getDataEntrega() {
        return dataEntrega;
    }

    @Override
    public String toString() {
        return " ID da doação: " + getId() +
                " | Item doado: " + itemDoacao.getNome() +
                " | Quantidade de itens doados: " + getQuantidadeEntregue() +
                " | Doador: " + doador.getNome() +
                " | Beneficiario: " + beneficiario.getNome() +
                " | Data de entrega: " + getDataEntrega();
    }

}
