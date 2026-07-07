USE healthflow_db;


DROP TABLE IF EXISTS item_receituario;
DROP TABLE IF EXISTS receituario;
DROP TABLE IF EXISTS prontuario;
DROP TABLE IF EXISTS consulta;
DROP TABLE IF EXISTS medicamento;
DROP TABLE IF EXISTS medico;
DROP TABLE IF EXISTS paciente;

CREATE TABLE paciente (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    cpf CHAR(11) NOT NULL UNIQUE,
    nome VARCHAR(150) NOT NULL,
    endereco VARCHAR(150) NOT NULL,
    contato VARCHAR(17) NOT NULL,
    plano_saude VARCHAR(150)
);


CREATE TABLE medico (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    crm VARCHAR(11) NOT NULL UNIQUE,
    nome VARCHAR(150) NOT NULL,
    especialidade VARCHAR(150) NOT NULL,
    contato VARCHAR(17) NOT NULL
);


CREATE TABLE medicamento (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    dosagem INT NOT NULL,
    tipoDosagem VARCHAR(150) NOT NULL,
    descricao VARCHAR(150) NOT NULL, -- obrigatório para descrever o motivo do médico ter prescrito a medicação
    observacao VARCHAR(150) NULL
);


CREATE TABLE consulta (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    dataHora DATETIME NOT NULL,
    dataHoraVolta DATETIME NOT NULL,
    observacao VARCHAR(150) NULL,

    paciente_id INT NOT NULL,
    FOREIGN KEY (paciente_id) REFERENCES paciente(id),

    medico_id INT NOT NULL,
    FOREIGN KEY (medico_id) REFERENCES medico(id)
);

CREATE TABLE prontuario (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(300) NOT NULL,
    observacao VARCHAR(150) NULL,

    consulta_id INT NOT NULL,
    FOREIGN KEY (consulta_id) REFERENCES consulta(codigo)
);


CREATE TABLE receituario (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    observacao VARCHAR(150) NULL,

    prontuario_id INT NOT NULL,
    FOREIGN KEY (prontuario_id) REFERENCES prontuario(codigo)
);


CREATE TABLE item_receituario (
    codigo INT PRIMARY KEY AUTO_INCREMENT,
    dosagem DOUBLE NOT NULL,
    intervaloEntreDoses TIME NOT NULL,
    observacao VARCHAR(150) NULL,

    receituario_id INT NOT NULL,
    FOREIGN KEY (receituario_id) REFERENCES receituario(codigo),

    medicamento_id INT NOT NULL,
    FOREIGN KEY (medicamento_id) REFERENCES medicamento(codigo)
);