# Controle de Estoque em Java

Sistema de controle de estoque feito na faculdade para praticar orientação a objetos: cadastro, listagem, busca e remoção de produtos, com duas interfaces para a mesma regra de negócio, um menu no terminal e uma janela em Java Swing.

**Stack:** Java 17+ · Swing · Collections (`ArrayList`)

![Janela do controle de estoque com três produtos listados](docs/tela.png)

## Sobre

Projeto acadêmico do curso de Análise e Desenvolvimento de Sistemas (UNINOVE). O objetivo foi aplicar encapsulamento e separar a regra de negócio da interface num caso real: controlar produtos, quantidades e preços.

## Funcionalidades

- Cadastrar produto (ID, nome, quantidade e preço)
- Listar todos os produtos
- Buscar produto por ID
- Remover produto
- Duas interfaces: menu no terminal (`Main`) e janela desktop (`TelaEstoque`)

## Como executar

**Requisitos:** JDK 17 ou mais novo.

```bash
javac -encoding UTF-8 -d out src/*.java

java -cp out Main          # menu no terminal
java -cp out TelaEstoque   # janela em Swing
```

Exemplo no terminal:

```
=== SISTEMA DE CONTROLE DE ESTOQUE ===
1 - Cadastrar produto
2 - Listar produtos
3 - Buscar produto por ID
4 - Remover produto
0 - Sair
Escolha uma opção:
```

## Estrutura

```
src/
├── Produto.java       dados do produto (id, nome, quantidade, preço)
├── Estoque.java       regras: adicionar, listar, buscarPorId, remover
├── Main.java          menu no terminal
└── TelaEstoque.java   janela em Swing
docs/
└── tela.png           captura da janela
```

`Produto` guarda os dados, `Estoque` concentra as regras e as duas telas só conversam com o `Estoque`. A busca por ID fica num único método, reaproveitado pela remoção.

## Próximos passos

- Testes automatizados com JUnit
- Persistência em arquivo ou banco (hoje os dados ficam só na memória)
- Validação de entrada no menu do terminal (texto no lugar de número encerra o programa)
- Um método no `Estoque` que devolva a lista de produtos, em vez de a janela buscar ID por ID

## Autor

**André Martins** · [Portfólio](https://andre-smartins.vercel.app) · [LinkedIn](https://www.linkedin.com/in/andre-smartins/) · [GitHub](https://github.com/A-Martins96)

## Licença

[MIT](LICENSE)
