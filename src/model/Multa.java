package model;

import java.time.LocalDateTime;

public class Multa {

    private int multaId;
    private Usuario usuario;
    private Emprestimo emprestimo;
    private double valor;
    private LocalDateTime dataAplicacao;
    private LocalDateTime dataPagamento;
    private String status;   // ATIVA, PAGA
    private String motivo;

    public Multa(int multaId, Usuario usuario, Emprestimo emprestimo,
                 double valor, LocalDateTime dataAplicacao,
                 LocalDateTime dataPagamento, String status, String motivo) {

        this.multaId = multaId;
        this.usuario = usuario;
        this.emprestimo = emprestimo;
        this.valor = valor;
        this.dataAplicacao = dataAplicacao;
        this.dataPagamento = dataPagamento;
        this.status = status;
        this.motivo = motivo;
    }

    // ===== GETTERS =====

    public int getMultaId() {
        return multaId;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Emprestimo getEmprestimo() {
        return emprestimo;
    }

    public double getValor() {
        return valor;
    }

    public LocalDateTime getDataAplicacao() {
        return dataAplicacao;
    }

    // Getter usado pelas telas (compatibilidade)
    public LocalDateTime getDataGeracao() {
        return dataAplicacao;
    }

    public LocalDateTime getDataPagamento() {
        return dataPagamento;
    }

    public String getStatus() {
        return status;
    }

    public String getMotivo() {
        return motivo;
    }

    // ===== SETTERS (opcionais, mas úteis) =====

    public void setStatus(String status) {
        this.status = status;
    }

    public void setDataPagamento(LocalDateTime dataPagamento) {
        this.dataPagamento = dataPagamento;
    }

    // ===== toString (importante para JComboBox) =====
    @Override
    public String toString() {
        return "Multa #" + multaId +
                " | Usuário: " + (usuario != null ? usuario.getNome() : "-") +
                " | Valor: R$ " + valor +
                " | Status: " + status;
    }
}
