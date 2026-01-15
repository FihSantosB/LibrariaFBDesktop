package model;

import java.time.LocalDateTime;

public class Emprestimo {
    private int emprestimoId;
    private Usuario usuario;
    private Item item;
    private LocalDateTime dataEmprestimo;
    private LocalDateTime dataDevolucaoPrevista;
    private LocalDateTime dataDevolucaoReal;
    private double multa;
    private String status; // ATIVO, DEVOLVIDO, ATRASADO...

    public Emprestimo(int emprestimoId, Usuario usuario, Item item,
                      LocalDateTime dataEmprestimo, LocalDateTime dataDevolucaoPrevista,
                      LocalDateTime dataDevolucaoReal, double multa, String status) {
        this.emprestimoId = emprestimoId;
        this.usuario = usuario;
        this.item = item;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
        this.dataDevolucaoReal = dataDevolucaoReal;
        this.multa = multa;
        this.status = status;
    }

    public int getEmprestimoId() { return emprestimoId; }
    public void setEmprestimoId(int emprestimoId) { this.emprestimoId = emprestimoId; }

    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    public Item getItem() { return item; }
    public void setItem(Item item) { this.item = item; }

    public LocalDateTime getDataEmprestimo() { return dataEmprestimo; }
    public void setDataEmprestimo(LocalDateTime dataEmprestimo) { this.dataEmprestimo = dataEmprestimo; }

    public LocalDateTime getDataDevolucaoPrevista() { return dataDevolucaoPrevista; }
    public void setDataDevolucaoPrevista(LocalDateTime dataDevolucaoPrevista) { this.dataDevolucaoPrevista = dataDevolucaoPrevista; }

    public LocalDateTime getDataDevolucaoReal() { return dataDevolucaoReal; }
    public void setDataDevolucaoReal(LocalDateTime dataDevolucaoReal) { this.dataDevolucaoReal = dataDevolucaoReal; }

    public double getMulta() { return multa; }
    public void setMulta(double multa) { this.multa = multa; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getDataRetirada() { return dataEmprestimo; }

    @Override
    public String toString() {
        return "Emprestimo{" +
                "emprestimoId=" + emprestimoId +
                ", usuario=" + (usuario != null ? usuario.getNome() : "null") +
                ", item=" + (item != null ? item.getTitulo() : "null") +
                ", dataEmprestimo=" + dataEmprestimo +
                ", prevista=" + dataDevolucaoPrevista +
                ", status='" + status + '\'' +
                '}';
    }
}
