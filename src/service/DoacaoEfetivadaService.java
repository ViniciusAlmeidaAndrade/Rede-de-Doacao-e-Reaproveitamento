package service;

import model.DoacaoEfetivada;
import repository.DadosRepository;
import middleware.Validacoes;

public class DoacaoEfetivadaService {
    private DadosRepository repository;
    private Validacoes validacoes;

    public DoacaoEfetivadaService(DadosRepository repository,Validacoes validacoes){
        this.repository = repository;
        this.validacoes = validacoes;
    }

    public void listarDoacoesRealizadas(){

        System.out.println("\n===== Relatório de Doações Realizadas =====");
        validacoes.validarListaNaoVazia(repository.getDoacoesEfetivadas(), "Doações Realizadas");

        int totalItensEntregues = 0;

        int contador = 1;

        for (DoacaoEfetivada doacao : repository.getDoacoesEfetivadas()) {
            System.out.println(contador + " - " + doacao);
            totalItensEntregues += doacao.getQuantidadeEntregue();
            contador++;
        }

        System.out.println("\nTotal de doacoes realizadas: " + repository.getDoacoesEfetivadas().size());
        System.out.println("Total de itens entregues: " + totalItensEntregues);
    }
}
