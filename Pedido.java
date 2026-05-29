package passafomelanches;

import java.util.Date;

public class Caixa {
    private int id;
    private Date dataAbertura;
    private double saldoInicial;
    private double saldoFinal;
    private double totalEntradas; // Soma de todos os pedidos pagos
    private double totalSaidas;  // Pagamentos a fornecedores ou sangrias
    private String status;       // "Aberto" ou "Fechado"

    public Caixa(double saldoInicial) {
        this.dataAbertura = new Date();
        this.saldoInicial = saldoInicial;
        this.totalEntradas = 0.0;
        this.totalSaidas = 0.0;
        this.status = "Aberto";
    }

    // RF00X 5 – Fechamento e Conciliação de Caixa
    public void registrarEntrada(double valor) {
        if (this.status.equals("Aberto")) {
            this.totalEntradas += valor;
        }
    }

    public void registrarSaida(double valor) {
        if (this.status.equals("Aberto")) {
            this.totalSaidas += valor;
        }
    }

    public void fecharCaixa() {
        this.saldoFinal = (saldoInicial + totalEntradas) - totalSaidas;
        this.status = "Fechado";
    }

    // Getters para Relatórios (RF00X 6)
    public double getSaldoFinal() { return saldoFinal; }
    public String getStatus() { return status; }
}