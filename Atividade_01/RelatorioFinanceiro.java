package Atividade_01;

public class RelatorioFinanceiro {

    private final GeradorRelatorio gerador;

    public RelatorioFinanceiro(GeradorRelatorio gerador) {
        this.gerador = gerador;
    }

    public void gerarRelatorio() {
        gerador.gerar();
    }
}