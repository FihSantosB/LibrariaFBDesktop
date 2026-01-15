package data;

import model.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioMemoria {

    private static final RepositorioMemoria INSTANCE = new RepositorioMemoria();

    public static RepositorioMemoria getInstance() {
        return INSTANCE;
    }

    private final List<Usuario> usuarios = new ArrayList<>();
    private final List<Item> itens = new ArrayList<>();
    private final List<Emprestimo> emprestimos = new ArrayList<>();
    private final List<Reserva> reservas = new ArrayList<>();
    private final List<Multa> multas = new ArrayList<>();
    private final List<Log> logs = new ArrayList<>();

    // Config global (1 registro)
    private Configuracao configuracao;

    private Usuario usuarioLogado;

    private int seqUsuario = 1;
    private int seqItem = 1;
    private int seqEmprestimo = 1;
    private int seqReserva = 1;
    private int seqMulta = 1;
    private int seqLog = 1;

    private RepositorioMemoria() {
        seed();
    }

    private void seed() {
        // Configuração global
        configuracao = new Configuracao(
                1,
                7,  // prazo livros
                5,  // prazo revistas
                5,  // prazo hqs
                2.0, // multa dia
                1,   // limite renovação (aqui não implementamos renovação na etapa 3, mas fica no config)
                3,   // limite itens por usuário
                3,   // dias reserva
                LocalDateTime.now()
        );

        // Usuário admin para login
        Usuario admin = new Usuario(seqUsuario++, "Admin", "000.000.000-00", "admin@local",
                "0000-0000", "123", "ADMIN", "ATIVO", LocalDateTime.now());
        usuarios.add(admin);

        // Alguns usuários
        usuarios.add(new Usuario(seqUsuario++, "Ana Souza", "123.456.789-00", "ana@email.com",
                "99999-1111", "123", "CLIENTE", "ATIVO", LocalDateTime.now()));
        usuarios.add(new Usuario(seqUsuario++, "Bruno Lima", "987.654.321-00", "bruno@email.com",
                "98888-2222", "123", "CLIENTE", "ATIVO", LocalDateTime.now()));

        // Alguns itens
        itens.add(new Item(seqItem++, "Dom Casmurro", "Machado de Assis", "Editora X", "123456",
                "Romance", 1899, "Clássico da literatura brasileira.", 2,
                "A1", "LIVRO", "DISPONIVEL", null, LocalDateTime.now()));

        itens.add(new Item(seqItem++, "Turma da Mônica #1", "Mauricio de Sousa", "Editora Y", "999999",
                "HQ", 1970, "HQ clássica.", 0,
                "B2", "HQ", "DISPONIVEL", null, LocalDateTime.now()));

        registrarLog(0, "SEED", "sistema", 0, null, "Dados iniciais carregados");
    }

    public Usuario getUsuarioLogado() { return usuarioLogado; }

    public boolean autenticar(String email, String senha) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email) && u.getSenha().equals(senha) && "ATIVO".equalsIgnoreCase(u.getStatus())) {
                usuarioLogado = u;
                registrarLog(u.getUsuarioId(), "LOGIN", "usuarios", u.getUsuarioId(), null, "Login realizado");
                return true;
            }
        }
        registrarLog(0, "LOGIN_FALHA", "usuarios", 0, null, "Falha no login: " + email);
        return false;
    }

    public void logout() {
        if (usuarioLogado != null) {
            registrarLog(usuarioLogado.getUsuarioId(), "LOGOUT", "usuarios", usuarioLogado.getUsuarioId(), null, "Logout realizado");
        }
        usuarioLogado = null;
    }

    // ====== GET LISTAS ======
    public List<Usuario> getUsuarios() { return usuarios; }
    public List<Item> getItens() { return itens; }
    public List<Emprestimo> getEmprestimos() { return emprestimos; }
    public List<Reserva> getReservas() { return reservas; }
    public List<Multa> getMultas() { return multas; }
    public List<Log> getLogs() { return logs; }
    public Configuracao getConfiguracao() { return configuracao; }

    // ====== CRUD SIMPLES ======
    public Usuario adicionarUsuario(String nome, String cpf, String email, String telefone, String senha, String tipo) {
        Usuario u = new Usuario(seqUsuario++, nome, cpf, email, telefone, senha, tipo, "ATIVO", LocalDateTime.now());
        usuarios.add(u);
        registrarLog(getIdLogadoSeguro(), "CREATE", "usuarios", u.getUsuarioId(), null, "Criado: " + u);
        return u;
    }

    public Item adicionarItem(String titulo, String autor, String tipo, int quantidade) {
        Item it = new Item(seqItem++, titulo, autor, "", "", "", null, "", quantidade,
                "", tipo, "DISPONIVEL", null, LocalDateTime.now());
        itens.add(it);
        registrarLog(getIdLogadoSeguro(), "CREATE", "itens", it.getItemId(), null, "Criado: " + it);
        return it;
    }

    public Emprestimo registrarEmprestimo(Usuario usuario, Item item) {
        if (usuario == null || item == null) throw new IllegalArgumentException("Usuário ou item inválido.");
        if (!item.estaDisponivelParaEmprestimo()) throw new IllegalStateException("Item indisponível.");

        // Regra simples: limite de itens por usuário
        int ativosUsuario = 0;
        for (Emprestimo e : emprestimos) {
            if (e.getUsuario().getUsuarioId() == usuario.getUsuarioId() && "ATIVO".equalsIgnoreCase(e.getStatus())) {
                ativosUsuario++;
            }
        }
        if (ativosUsuario >= configuracao.getLimiteItensUsuario()) {
            throw new IllegalStateException("Usuário atingiu o limite de empréstimos ativos.");
        }

        int id = seqEmprestimo++;
        LocalDateTime agora = LocalDateTime.now();
        long prazoDias = prazoPorTipo(item.getTipoItem());
        LocalDateTime prevista = agora.plusDays(prazoDias);

        Emprestimo emp = new Emprestimo(id, usuario, item, agora, prevista, null, 0.0, "ATIVO");
        emprestimos.add(emp);

        item.setQuantidade(item.getQuantidade() - 1);

        registrarLog(getIdLogadoSeguro(), "CREATE", "emprestimos", emp.getEmprestimoId(), null, "Registrado: " + emp);
        return emp;
    }

    public void devolverEmprestimo(Emprestimo emp) {
        if (emp == null) return;
        if (!"ATIVO".equalsIgnoreCase(emp.getStatus())) return;

        emp.setStatus("DEVOLVIDO");
        emp.setDataDevolucaoReal(LocalDateTime.now());

        // devolve item ao estoque
        Item item = emp.getItem();
        item.setQuantidade(item.getQuantidade() + 1);

        registrarLog(getIdLogadoSeguro(), "UPDATE", "emprestimos", emp.getEmprestimoId(), null, "Devolvido: " + emp);
    }

    public Reserva registrarReserva(Usuario usuario, Item item) {
        if (usuario == null || item == null) throw new IllegalArgumentException("Usuário ou item inválido.");

        int id = seqReserva++;
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime expira = agora.plusDays(configuracao.getDiasReserva());
        Reserva r = new Reserva(id, usuario, item, agora, expira, "ATIVA");
        reservas.add(r);

        registrarLog(getIdLogadoSeguro(), "CREATE", "reservas", id, null, "Registrada: " + r);
        return r;
    }

    public Multa registrarMulta(Usuario usuario, Emprestimo emprestimo, double valor, String motivo) {
        int id = seqMulta++;
        Multa m = new Multa(id, usuario, emprestimo, valor, LocalDateTime.now(), null, "PENDENTE", motivo);
        multas.add(m);
        registrarLog(getIdLogadoSeguro(), "CREATE", "multas", id, null, "Registrada: " + m);
        return m;
    }

    public void atualizarConfiguracao(int prazoLivros, int prazoRevistas, int prazoHqs, double multaDia,
                                      int limiteRenovacoes, int limiteItensUsuario, int diasReserva) {
        
        configuracao = new Configuracao(
                1, prazoLivros, prazoRevistas, prazoHqs, multaDia,
                limiteRenovacoes, limiteItensUsuario, diasReserva,
                LocalDateTime.now()
        );
        registrarLog(getIdLogadoSeguro(), "UPDATE", "configuracoes", 1, null, "Configuração atualizada");
    }

    private long prazoPorTipo(String tipoItem) {
        if (tipoItem == null) return configuracao.getPrazoEmprestimoLivros();
        String t = tipoItem.toUpperCase();
        if (t.contains("REV")) return configuracao.getPrazoEmprestimoRevistas();
        if (t.contains("HQ")) return configuracao.getPrazoEmprestimoHqs();
        return configuracao.getPrazoEmprestimoLivros();
    }

    private int getIdLogadoSeguro() {
        return (usuarioLogado != null) ? usuarioLogado.getUsuarioId() : 0;
    }

    private void registrarLog(int usuarioId, String acao, String tabela, int idRegistro, String dadosAntigos, String novosDados) {
        Log log = new Log(seqLog++, usuarioId, acao, tabela, idRegistro, dadosAntigos, novosDados, LocalDateTime.now(), "127.0.0.1");
        logs.add(log);
    }
    
    public void cancelarReserva(model.Reserva reserva) {
    if (reserva == null) return;
    reserva.setStatus("CANCELADA");
    }
}
