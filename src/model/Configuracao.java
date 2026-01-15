package model;

import java.time.LocalDateTime;

public class Configuracao {
    private int configId;
    private int prazoEmprestimoLivros;
    private int prazoEmprestimoRevistas;
    private int prazoEmprestimoHqs;
    private double valorMultaDia;
    private int limiteRenovacoes;
    private int limiteItensUsuario;
    private int diasReserva;
    private LocalDateTime dataAtualizacao;

    public Configuracao(int configId, int prazoEmprestimoLivros, int prazoEmprestimoRevistas, int prazoEmprestimoHqs,
                        double valorMultaDia, int limiteRenovacoes, int limiteItensUsuario,
                        int diasReserva, LocalDateTime dataAtualizacao) {
        this.configId = configId;
        this.prazoEmprestimoLivros = prazoEmprestimoLivros;
        this.prazoEmprestimoRevistas = prazoEmprestimoRevistas;
        this.prazoEmprestimoHqs = prazoEmprestimoHqs;
        this.valorMultaDia = valorMultaDia;
        this.limiteRenovacoes = limiteRenovacoes;
        this.limiteItensUsuario = limiteItensUsuario;
        this.diasReserva = diasReserva;
        this.dataAtualizacao = dataAtualizacao;
    }

    @Override
    public String toString() {
        return "Configuracao{" +
                "configId=" + configId +
                ", prazoEmprestimoLivros=" + prazoEmprestimoLivros +
                ", valorMultaDia=" + valorMultaDia +
                '}';
    }
 public int getPrazoEmprestimoLivros() { return prazoEmprestimoLivros; }
 public int getPrazoEmprestimoRevistas() { return prazoEmprestimoRevistas; }
 public int getPrazoEmprestimoHqs() { return prazoEmprestimoHqs; }
 public double getValorMultaDia() { return valorMultaDia; }
 public int getLimiteRenovacoes() { return limiteRenovacoes; }
 public int getLimiteItensUsuario() { return limiteItensUsuario; }
 public int getDiasReserva() { return diasReserva; }
}
