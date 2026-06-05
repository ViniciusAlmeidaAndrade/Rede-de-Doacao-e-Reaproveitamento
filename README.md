# Rede Solidária de Doação e Reaproveitamento

## Descrição

O objetivo desse projeto é construir uma aplicação orientada a objetos em Java que simule uma plataforma de doações, com foco em organização, regras de negócio, persistência de dados e responsabilidade social.

Muitas pessoas e organizações têm itens em bom estado que poderiam ser reaproveitados, mas faltam organização, priorização e rastreabilidade. Ao mesmo tempo, famílias, ONGs, escolas, abrigos e comunidades precisam de roupas, alimentos não perecíveis, materiais escolares, móveis e itens básicos.

A proposta do sistema é permitir:

- cadastrar doadores;
- cadastrar beneficiários;
- registrar itens para doação;
- criar solicitações de itens;
- acompanhar o status das solicitações;
- controlar estoque dos itens;
- registrar doações concluídas;
- gerar relatório de doações realizadas;
- manter os dados salvos em banco SQLite.

---

## Objetivos de Desenvolvimento Sustentável

O projeto contribui com reflexões sobre os Objetivos de Desenvolvimento Sustentável, principalmente:

- ODS 1 - Erradicação da Pobreza;
- ODS 2 - Fome Zero e Agricultura Sustentável;
- ODS 10 - Redução das Desigualdades;
- ODS 12 - Consumo e Produção Responsáveis.

A aplicação ajuda a organizar doações, reduzir desperdícios e facilitar o reaproveitamento de itens que ainda podem atender pessoas ou instituições em situação de necessidade.

---

## Tecnologias Utilizadas

- Java 21;
- SQLite;
- JDBC SQLite;
- Git e GitHub;
- IntelliJ IDEA;
- Draw.io.

---

## Como Executar

Pré-requisitos:

- Java 21 instalado;
- arquivo `lib/sqlite-jdbc.jar` presente no projeto.

Compilar no Windows:

```bash
javac -cp "lib\sqlite-jdbc.jar" -d bin src\*.java src\model\*.java src\repository\*.java src\middleware\*.java src\exception\*.java src\service\*.java src\util\*.java
```

Executar no Windows:

```bash
java -cp "bin;lib\sqlite-jdbc.jar" Main
```

Ao iniciar, o sistema cria automaticamente o banco local em:

```bash
data/rede_doacao.db
```

Esse arquivo é gerado pelo sistema e não precisa ser enviado para o repositório.

---

## Funcionalidades Implementadas

- cadastro de doadores;
- cadastro de beneficiários;
- cadastro de itens para doação;
- listagem de doadores, beneficiários e itens;
- filtro de itens por categoria e status;
- criação de solicitações;
- listagem de solicitações;
- filtro de solicitações por status;
- atualização de status da solicitação;
- controle de estoque;
- associação entre item e doador;
- registro de doações efetivadas;
- relatório de doações realizadas;
- persistência de dados com SQLite.

---

## Regras de Negócio

O sistema possui validações para:

- campos obrigatórios;
- quantidade maior que zero;
- item existente;
- item disponível;
- estoque suficiente para solicitação;
- lista não vazia antes de listar ou selecionar dados;
- opções válidas para tipo de doador, tipo de beneficiário, prioridade, categoria, conservação e status.

Fluxo de status da solicitação:

- `Pendente -> Aprovada`;
- `Pendente -> Recusada`;
- `Pendente -> Cancelada`;
- `Aprovada -> Concluida`.

Quando uma solicitação é aprovada, a quantidade solicitada é abatida do estoque do item. Quando a solicitação é concluída, o sistema registra uma doação efetivada.

---

## Persistência de Dados

A persistência foi feita com SQLite. O sistema salva e carrega:

- doadores;
- beneficiários;
- itens de doação;
- solicitações;
- doações efetivadas.

As tabelas são criadas automaticamente pela classe `InicializadorBanco`.

O carregamento dos dados é feito pela classe `CarregarBanco`, mantendo os IDs salvos no banco para preservar os vínculos entre:

- item e doador;
- solicitação e beneficiário;
- solicitação e item;
- doação efetivada, item, doador e beneficiário.

---

## Relatório de Doações Realizadas

O relatório mostra as doações concluídas no sistema com:

- ID da doação;
- item doado;
- quantidade entregue;
- doador;
- beneficiário;
- data de entrega.

Também mostra:

- total de doações realizadas;
- total de itens entregues.

---

## Estrutura do Projeto

```bash
src/
├─ exception/
├─ middleware/
├─ model/
├─ repository/
├─ service/
├─ util/
└─ Main.java
```

Principais responsabilidades:

- `model`: classes principais do sistema;
- `service`: regras de uso, cadastros, listagens e atualizações;
- `repository`: armazenamento em memória, conexão e carregamento do banco;
- `middleware`: validações e leitura de entrada;
- `util`: menu do sistema;
- `exception`: exceção de regra de negócio.

---

## Teste Funcional

Fluxo usado para validar o sistema:

1. cadastrar doador;
2. cadastrar beneficiário;
3. cadastrar item para doação;
4. criar solicitação;
5. aprovar solicitação;
6. concluir solicitação;
7. listar relatório de doações realizadas;
8. reiniciar o sistema;
9. listar novamente o relatório para confirmar a persistência.

Resultado esperado:

- os dados continuam salvos após reiniciar;
- o estoque do item é atualizado;
- a solicitação fica como `Concluida`;
- a doação aparece no relatório.

---

## Modelagem

<div align="center">
  <p><i>Modelagem de Classes</i></p>
  <img src="docs/Modelagem_de_classes.drawio.png" width="350px" height="400" />
</div>

<div align="center">
  <p><i>Diagrama de Classes</i></p>
  <img src="docs/Diagrama de classes_java.drawio.png" width="400px" height="600"/>
</div>

<div align="center">
  <p><i>Diagrama do Banco de Dados</i></p>
  <img src="docs/Diagrama_Banco_de_Dados.png" width="550px" height="350"/>
</div>

---

## Considerações Finais

O sistema simula uma rede de doação e reaproveitamento com foco em responsabilidade social. A solução permite organizar doadores, beneficiários, itens disponíveis, solicitações e entregas concluídas.

Com a persistência em SQLite, os dados permanecem salvos após o encerramento do sistema, tornando a aplicação mais próxima de um sistema real. O relatório de doações realizadas ajuda a dar rastreabilidade às entregas e pode ser usado como evidência do impacto social gerado.
