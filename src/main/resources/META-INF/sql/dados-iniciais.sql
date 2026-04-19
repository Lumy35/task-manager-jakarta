-- Ativar extensão para gerar UUIDs
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Inserindo membros
INSERT INTO member (id, name, email) VALUES
(gen_random_uuid(), 'Alice Silva', 'alice.silva@example.com'),
(gen_random_uuid(), 'Bruno Costa', 'bruno.costa@example.com'),
(gen_random_uuid(), 'Carla Mendes', 'carla.mendes@example.com');

-- Inserindo tarefas
INSERT INTO task (id, titulo, descricao, member_id, prioridade, deadline)
VALUES
(
  gen_random_uuid(),
  'Implementar login',
  'Criar tela e lógica de autenticação',
  (SELECT id FROM member WHERE name = 'Alice Silva' LIMIT 1),
  'ALTA',
  DATE '2026-04-30'
),
(
  gen_random_uuid(),
  'Revisar documentação',
  'Atualizar manual do usuário',
  (SELECT id FROM member WHERE name = 'Bruno Costa' LIMIT 1),
  'MEDIA',
  DATE '2026-05-10'
),
(
  gen_random_uuid(),
  'Testes automatizados',
  'Escrever casos de teste para módulo financeiro',
  (SELECT id FROM member WHERE name = 'Carla Mendes' LIMIT 1),
  'BAIXA',
  DATE '2026-05-20'
);