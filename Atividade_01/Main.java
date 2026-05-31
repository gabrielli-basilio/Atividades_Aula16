package Atividade_01;

public class Main {
    public static void main(String[] args) {

        GeradorRelatorio pdf = new GeradorPDF();

        RelatorioFinanceiro relatorio = new RelatorioFinanceiro(pdf);
        relatorio.gerarRelatorio();

        EmailService email = new EmailService();
        email.enviarEmail(
            "cliente@email.com",
            "Seu relatório foi gerado."
        );
    }
}