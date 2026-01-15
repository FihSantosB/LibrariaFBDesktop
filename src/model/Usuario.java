package model;

import java.time.LocalDateTime;

public class Usuario {
    private int usuarioId;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String senha;       // em projeto real: guardar hash
    private String tipoUsuario; // ADMIN, BIBLIOTECARIO, CLIENTE
    private String status;      // ATIVO, INATIVO
    private LocalDateTime dataCadastro;

    public Usuario(int usuarioId, String nome, String cpf, String email, String telefone,
                   String senha, String tipoUsuario, String status, LocalDateTime dataCadastro) {
        this.usuarioId = usuarioId;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.senha = senha;
        this.tipoUsuario = tipoUsuario;
        this.status = status;
        this.dataCadastro = dataCadastro;
    }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }

   @Override
   public String toString() {
       String n = (nome != null && !nome.isBlank()) ? nome : "Usuário";
    String e = (email != null && !email.isBlank()) ? email : "sem email";
    return n + " (" + e + ")";
        }
}
