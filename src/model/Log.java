package model;

import java.time.LocalDateTime;

public class Log {

    private int logId;
    private int usuarioId;
    private String acao;
    private String tabelaAfetada;
    private int idRegistro;
    private String dadosAnteriores;
    private String novosDados;
    private LocalDateTime dataLog;
    private String ipAddress;

    public Log(int logId, int usuarioId, String acao, String tabelaAfetada,
               int idRegistro, String dadosAnteriores,
               String novosDados, LocalDateTime dataLog, String ipAddress) {
        this.logId = logId;
        this.usuarioId = usuarioId;
        this.acao = acao;
        this.tabelaAfetada = tabelaAfetada;
        this.idRegistro = idRegistro;
        this.dadosAnteriores = dadosAnteriores;
        this.novosDados = novosDados;
        this.dataLog = dataLog;
        this.ipAddress = ipAddress;
    }

    // ===== GETTERS =====

    public int getLogId() {
        return logId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public String getAcao() {
        return acao;
    }

    public String getTabelaAfetada() {
        return tabelaAfetada;
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public String getDadosAnteriores() {
        return dadosAnteriores;
    }

    public String getNovosDados() {
        return novosDados;
    }

    // Getter usado pelo LogsPanel
    public LocalDateTime getData() {
        return dataLog;
    }

    public String getIpAddress() {
        return ipAddress;
    }

    // ===== toString =====
    @Override
    public String toString() {
        return "Log #" + logId +
                " | " + acao +
                " | " + tabelaAfetada +
                " | " + dataLog;
    }
}
