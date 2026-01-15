package model;

import java.time.LocalDateTime;

public class Reserva {

    private int reservaId;
    private Usuario usuario;
    private Item item;
    private LocalDateTime dataReserva;
    private LocalDateTime dataExpiracao;
    private String status; // ATIVA, CANCELADA, EXPIRADA

    public Reserva(int reservaId, Usuario usuario, Item item,
                   LocalDateTime dataReserva, LocalDateTime dataExpiracao, String status) {
        this.reservaId = reservaId;
        this.usuario = usuario;
        this.item = item;
        this.dataReserva = dataReserva;
        this.dataExpiracao = dataExpiracao;
        this.status = status;
    }

    // ===== GETTERS =====

    public int getReservaId() {
        return reservaId;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Item getItem() {
        return item;
    }

    public LocalDateTime getDataReserva() {
        return dataReserva;
    }

    public LocalDateTime getDataExpiracao() {
        return dataExpiracao;
    }

    public String getStatus() {
        return status;
    }

    // ===== SETTERS =====

    public void setStatus(String status) {
        this.status = status;
    }

    // ===== toString (usado em JComboBox) =====
    @Override
    public String toString() {
        return "Reserva #" + reservaId +
                " | " + (item != null ? item.getTitulo() : "-") +
                " | " + status;
    }
}
