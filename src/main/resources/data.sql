INSERT INTO jornada_trabalho (descricao) VALUES ('Jornada comercial 08h-17h');
INSERT INTO categoria_usuario (descricao) VALUES ('Colaborador CLT');
INSERT INTO nivel_acesso (descricao) VALUES ('Acesso geral');
INSERT INTO nivel_acesso (descricao) VALUES ('Acesso restrito');
INSERT INTO empresa (descricao, cnpj, endereco, bairro, cidade, estado, telefone)
VALUES ('Santander Bootcamp Demo', '00.000.000/0001-91', 'Av. Paulista, 1000', 'Bela Vista', 'Sao Paulo', 'SP', '1130000000');
INSERT INTO localidade (descricao, nivel_acesso_id) VALUES ('Recepcao', 1);
INSERT INTO localidade (descricao, nivel_acesso_id) VALUES ('Sala de servidores', 2);
INSERT INTO usuario (nome, categoria_usuario_id, empresa_id, nivel_acesso_id, jornada_trabalho_id, tolerancia, inicio_jornada, final_jornada)
VALUES ('Ana Souza', 1, 1, 1, 1, 15.00, TIMESTAMP '2026-01-01 08:00:00', TIMESTAMP '2026-01-01 17:00:00');
INSERT INTO tipo_data (descricao) VALUES ('Dia util');
INSERT INTO calendario (descricao, data_especial, tipo_data_id)
VALUES ('Expediente padrao', TIMESTAMP '2026-09-15 00:00:00', 1);
INSERT INTO ocorrencia (nome, descricao) VALUES ('Entrada regular', 'Batida de ponto sem ocorrencia');
