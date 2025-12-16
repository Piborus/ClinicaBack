CREATE TABLE paciente(
    id UUID PRIMARY KEY,
    nome VARCHAR(255),
    idade BIGINT,
    cpf VARCHAR(11),
    data_nascimento DATE,
    sexo VARCHAR(255),
    telefone BIGINT,
    endereco VARCHAR(255),
    email VARCHAR(255)
)