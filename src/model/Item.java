package model;

import java.time.LocalDateTime;

public class Item {
    private int itemId;
    private String titulo;
    private String autor;
    private String editora;
    private String isbn;
    private String genero;
    private Integer anoPublicacao;
    private String sinopse;
    private int quantidade;
    private String localizacao;
    private String tipoItem; // LIVRO, REVISTA, HQ...
    private String status;   // DISPONIVEL, INDISPONIVEL...
    private String capaUrl;
    private LocalDateTime dataCadastro;

    public Item(int itemId, String titulo, String autor, String editora, String isbn,
                String genero, Integer anoPublicacao, String sinopse, int quantidade,
                String localizacao, String tipoItem, String status, String capaUrl,
                LocalDateTime dataCadastro) {
        this.itemId = itemId;
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.isbn = isbn;
        this.genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.sinopse = sinopse;
        this.quantidade = quantidade;
        this.localizacao = localizacao;
        this.tipoItem = tipoItem;
        this.status = status;
        this.capaUrl = capaUrl;
        this.dataCadastro = dataCadastro;
    }

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getEditora() { return editora; }
    public void setEditora(String editora) { this.editora = editora; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public Integer getAnoPublicacao() { return anoPublicacao; }
    public void setAnoPublicacao(Integer anoPublicacao) { this.anoPublicacao = anoPublicacao; }

    public String getSinopse() { return sinopse; }
    public void setSinopse(String sinopse) { this.sinopse = sinopse; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getTipoItem() { return tipoItem; }
    public void setTipoItem(String tipoItem) { this.tipoItem = tipoItem; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCapaUrl() { return capaUrl; }
    public void setCapaUrl(String capaUrl) { this.capaUrl = capaUrl; }

    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }

    public boolean estaDisponivelParaEmprestimo() {
        return quantidade > 0 && (status == null || status.equalsIgnoreCase("DISPONIVEL"));
    }

    @Override
    public String toString() {
   
         String t = (titulo != null && !titulo.isBlank()) ? titulo : "Item";
         String a = (autor != null && !autor.isBlank()) ? autor : "Autor desconhecido";
         String tipo = (tipoItem != null && !tipoItem.isBlank()) ? tipoItem : "-";
        return t + " — " + a + " [" + tipo + "] (Qtd: " + quantidade + ")";
       }
}
