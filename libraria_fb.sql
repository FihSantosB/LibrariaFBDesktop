-- Criação do banco de dados
CREATE DATABASE IF NOT EXISTS libraria_fb_online;
USE libraria_fb_online;

-- Tabela de Usuários
CREATE TABLE IF NOT EXISTS Usuarios (
    usuario_id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    senha VARCHAR(255) NOT NULL,  -- Senha criptografada
    tipo_usuario ENUM('admin', 'bibliotecario', 'cliente') NOT NULL,
    data_cadastro DATETIME DEFAULT CURRENT_TIMESTAMP,
    status ENUM('ativo', 'inativo', 'bloqueado') DEFAULT 'ativo',
    CONSTRAINT chk_cpf_format CHECK (cpf REGEXP '^[0-9]{3}\.[0-9]{3}\.[0-9]{3}-[0-9]{2}$')
) ENGINE=InnoDB;

-- Tabela de Itens (Livros, HQs, Revistas, etc.)
CREATE TABLE IF NOT EXISTS Itens (
    item_id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    editora VARCHAR(100),
    isbn VARCHAR(20),
    genero VARCHAR(50),
    ano_publicacao INT,
    sinopse TEXT,
    quantidade INT NOT NULL DEFAULT 1,
    localizacao VARCHAR(50),
    tipo_item ENUM('livro', 'hq', 'revista', 'material_especial', 'audiobook', 'ebook') NOT NULL,
    status ENUM('disponivel', 'emprestado', 'reservado', 'consulta_local', 'manutencao') DEFAULT 'disponivel',
    capa_url VARCHAR(255),
    data_cadastro DATETIME DEFAULT CURRENT_TIMESTAMP,
    eh_rarro BOOLEAN DEFAULT FALSE,
    INDEX idx_titulo (titulo),
    INDEX idx_autor (autor),
    INDEX idx_isbn (isbn),
    INDEX idx_genero (genero)
) ENGINE=InnoDB;

-- Tabela de Empréstimos
CREATE TABLE IF NOT EXISTS Emprestimos (
    emprestimo_id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    item_id INT NOT NULL,
    data_emprestimo DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_devolucao_prevista DATETIME NOT NULL,
    data_devolucao_real DATETIME,
    multa DECIMAL(10,2) DEFAULT 0.00,
    status ENUM('ativo', 'devolvido', 'atrasado', 'renovado') DEFAULT 'ativo',
    FOREIGN KEY (usuario_id) REFERENCES Usuarios(usuario_id),
    FOREIGN KEY (item_id) REFERENCES Itens(item_id),
    INDEX idx_usuario (usuario_id),
    INDEX idx_item (item_id),
    INDEX idx_status (status),
    INDEX idx_devolucao (data_devolucao_prevista)
) ENGINE=InnoDB;

-- Tabela de Reservas
CREATE TABLE IF NOT EXISTS Reservas (
    reserva_id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    item_id INT NOT NULL,
    data_reserva DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_expiracao DATETIME NOT NULL,
    status ENUM('ativa', 'cancelada', 'concluida', 'expirada') DEFAULT 'ativa',
    FOREIGN KEY (usuario_id) REFERENCES Usuarios(usuario_id),
    FOREIGN KEY (item_id) REFERENCES Itens(item_id),
    INDEX idx_usuario_item (usuario_id, item_id),
    INDEX idx_status (status),
    INDEX idx_expiracao (data_expiracao)
) ENGINE=InnoDB;

-- Tabela de Multas (para registro detalhado)
CREATE TABLE IF NOT EXISTS Multas (
    multa_id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    emprestimo_id INT NOT NULL,
    valor DECIMAL(10,2) NOT NULL,
    data_aplicacao DATETIME DEFAULT CURRENT_TIMESTAMP,
    data_pagamento DATETIME,
    status ENUM('pendente', 'paga', 'isenta') DEFAULT 'pendente',
    motivo VARCHAR(255),
    FOREIGN KEY (usuario_id) REFERENCES Usuarios(usuario_id),
    FOREIGN KEY (emprestimo_id) REFERENCES Emprestimos(emprestimo_id),
    INDEX idx_usuario (usuario_id),
    INDEX idx_status (status)
) ENGINE=InnoDB;

-- Tabela de Configurações do Sistema
CREATE TABLE IF NOT EXISTS Configuracoes (
    config_id INT AUTO_INCREMENT PRIMARY KEY,
    prazo_emprestimo_livros INT DEFAULT 7,  -- dias
    prazo_emprestimo_revistas INT DEFAULT 3, -- dias
    prazo_emprestimo_hqs INT DEFAULT 5,      -- dias
    valor_multa_dia DECIMAL(10,2) DEFAULT 1.00,
    limite_renovacoes INT DEFAULT 2,
    limite_itens_usuario INT DEFAULT 5,
    dias_reserva INT DEFAULT 2,
    data_atualizacao DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB;

-- Tabela de Histórico de Ações (logs)
CREATE TABLE IF NOT EXISTS Logs (
    log_id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT,
    acao VARCHAR(50) NOT NULL,
    tabela_afetada VARCHAR(50),
    id_registro INT,
    dados_anteriores TEXT,
    novos_dados TEXT,
    data_log DATETIME DEFAULT CURRENT_TIMESTAMP,
    ip_address VARCHAR(45),
    FOREIGN KEY (usuario_id) REFERENCES Usuarios(usuario_id),
    INDEX idx_acao (acao),
    INDEX idx_data (data_log)
) ENGINE=InnoDB;

-- 1. INSERÇÃO DE DADOS (povoamento das tabelas)

-- Inserir 5 usuários
INSERT INTO Usuarios (nome, cpf, email, telefone, senha, tipo_usuario) VALUES
('Administrador', '123.456.789-01', 'admin@libraria.com', '(11) 9999-9999', SHA2('admin123', 256), 'admin'),
('Funcionário 1', '234.567.890-12', 'func1@libraria.com', '(11) 8888-8888', SHA2('func123', 256), 'bibliotecario'),
('Cliente 1', '345.678.901-23', 'cliente1@email.com', '(11) 7777-7777', SHA2('cliente123', 256), 'cliente'),
('Cliente 2', '456.789.012-34', 'cliente2@email.com', '(11) 6666-6666', SHA2('cliente456', 256), 'cliente'),
('Cliente 3', '567.890.123-45', 'cliente3@email.com', '(11) 5555-5555', SHA2('cliente789', 256), 'cliente');

-- Inserir 5 itens
INSERT INTO Itens (titulo, autor, editora, isbn, genero, ano_publicacao, quantidade, tipo_item, status) VALUES
('Dom Casmurro', 'Machado de Assis', 'Editora A', '978-85-1234-567-8', 'Literatura', 1899, 5, 'livro', 'disponivel'),
('O Senhor dos Anéis', 'J.R.R. Tolkien', 'Editora B', '978-85-4321-987-6', 'Fantasia', 1954, 3, 'livro', 'disponivel'),
('Batman: Ano Um', 'Frank Miller', 'DC Comics', '978-85-5555-123-4', 'Quadrinhos', 1987, 2, 'hq', 'disponivel'),
('Revista Veja', 'Vários', 'Abril', '977-0100-1234-5', 'Jornalismo', 2023, 10, 'revista', 'disponivel'),
('1984', 'George Orwell', 'Editora C', '978-85-359-1067-8', 'Ficção', 1949, 4, 'livro', 'disponivel');

-- Inserir 5 empréstimos
INSERT INTO Emprestimos (usuario_id, item_id, data_emprestimo, data_devolucao_prevista, status) VALUES
(3, 1, '2023-10-01 10:00:00', '2023-10-08 10:00:00', 'devolvido'),
(3, 2, '2023-10-15 14:30:00', '2023-10-22 14:30:00', 'ativo'),
(4, 3, '2023-10-10 11:15:00', '2023-10-15 11:15:00', 'atrasado'),
(5, 4, '2023-10-20 09:45:00', '2023-10-23 09:45:00', 'ativo'),
(5, 5, '2023-10-05 16:20:00', '2023-10-12 16:20:00', 'devolvido');

-- Inserir 5 reservas
INSERT INTO Reservas (usuario_id, item_id, data_reserva, data_expiracao, status) VALUES
(3, 2, '2023-10-01 10:00:00', '2023-10-03 10:00:00', 'concluida'),
(4, 1, '2023-10-18 15:00:00', '2023-10-20 15:00:00', 'ativa'),
(5, 3, '2023-10-05 11:00:00', '2023-10-07 11:00:00', 'cancelada'),
(3, 4, '2023-10-15 14:00:00', '2023-10-17 14:00:00', 'expirada'),
(4, 5, '2023-10-20 09:00:00', '2023-10-22 09:00:00', 'ativa');

-- Inserir configurações do sistema
INSERT INTO Configuracoes (prazo_emprestimo_livros, prazo_emprestimo_revistas, prazo_emprestimo_hqs, valor_multa_dia, limite_renovacoes, limite_itens_usuario, dias_reserva) VALUES
(7, 3, 5, 2.50, 2, 3, 2);

-- 2. EXIBIÇÃO DOS DADOS

-- Mostrar todos os usuários
SELECT * FROM Usuarios;

-- Mostrar todos os itens
SELECT * FROM Itens;

-- Mostrar todos os empréstimos
SELECT * FROM Emprestimos;

-- Mostrar todas as reservas
SELECT * FROM Reservas;

-- Consultas específicas com WHERE
SELECT * FROM Usuarios WHERE tipo_usuario = 'cliente';
SELECT * FROM Itens WHERE tipo_item = 'livro' AND quantidade > 2;
SELECT * FROM Emprestimos WHERE status = 'ativo';
SELECT * FROM Reservas WHERE status = 'ativa' AND data_expiracao > NOW();

-- 3. EDIÇÃO DE DADOS (UPDATE)

-- Atualizar um usuário
UPDATE Usuarios SET telefone = '(11) 9999-0000' WHERE usuario_id = 1;

-- Atualizar um item
UPDATE Itens SET quantidade = 4, status = 'disponivel' WHERE item_id = 2;

-- Atualizar um empréstimo
UPDATE Emprestimos SET status = 'devolvido', data_devolucao_real = NOW() WHERE emprestimo_id = 2;

-- Atualizar uma reserva
UPDATE Reservas SET status = 'cancelada' WHERE reserva_id = 2;

-- 4. EXCLUSÃO DE DADOS (DELETE)

-- Deletar um usuário (que não tenha empréstimos/reservas ativas)
DELETE FROM Usuarios WHERE usuario_id = 5;

-- Deletar um item (que não esteja emprestado/reservado)
DELETE FROM Itens WHERE item_id = 5 AND status = 'disponivel';

-- Deletar empréstimos já devolvidos há mais de 1 mês
DELETE FROM Emprestimos WHERE status = 'devolvido' AND data_devolucao_real < DATE_SUB(NOW(), INTERVAL 1 MONTH);

-- Deletar reservas expiradas ou canceladas
DELETE FROM Reservas WHERE status IN ('expirada', 'cancelada');