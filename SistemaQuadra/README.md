# Sistema de Controle de Aluguel de Quadra Esportiva

## Descrição
Projeto desenvolvido em Java para simular o controle de aluguel de uma quadra esportiva.

Esta versão representa a solução **sem padrão MVC**, utilizando classes de domínio, uma classe de controle simples e uma classe `Main` para simulação.

## Tabelas identificadas

### Cliente
- id
- nome
- telefone

### Horario
- id
- faixaHorario
- valor

### Aluguel
- id
- data
- cliente_id
- horario_id
- valorCobrado

## Regras de negócio identificadas
- Não permitir cadastrar cliente com nome vazio
- Não permitir cadastrar horário com valor negativo
- Não permitir reservar um horário já ocupado na mesma data
- Permitir consultar os aluguéis realizados em uma data específica
- Calcular automaticamente o valor total quando o cliente alugar mais de um horário no mesmo dia

## Estrutura do projeto
- Cliente.java
- Horario.java
- Aluguel.java
- SistemaQuadra.java
- Main.java

## Simulação realizada na classe Main
Na classe `Main` foi simulada:
- criação de clientes
- criação de horários
- registro de aluguéis
- tentativa de registro de aluguel em horário já ocupado
- consulta dos aluguéis do dia
- cálculo do valor total do cliente no mesmo dia
