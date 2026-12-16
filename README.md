# PlayerDeMusicaJava

Aplicação em Java para gerenciamento e reprodução interativa de playlists, desenvolvida como projeto final da disciplina de **Estrutura de Dados (EC01007)**, da Faculdade de Engenharia da Computação e Telecomunicações da Universidade Federal do Pará. Professor: Victor Ferreira.

## Tema

Player de música no terminal, com **playlist**, **fila de reprodução** e **histórico**, construído sobre três estruturas de dados implementadas pela própria equipe:

| Uso no player | Estrutura própria |
| :--- | :--- |
| Playlist | `Lista<T>` (duplamente encadeada) |
| Fila de reprodução | `Fila<T>` (encadeada, FIFO) |
| Histórico de músicas tocadas | `Pilha<T>` (encadeada, LIFO) |

## Integrantes

- Emily Damasceno Guimarães - Matrícula: `202606840033`
- Gulia Coelho Conceição - Matrícula: `202606840013`
- Letícia Campos dos Anjos - Matrícula: `202606840017`
- Marcos Daniel Cavalleiro de Macedo dos Santos Reis - Matrícula: `202606840007`
- Sophia Allana de Sousa da Silva - Matrícula: `202606840046`

## Como Compilar, Testar e Executar

### Pré-requisitos

- **JDK 17 ou superior** (o projeto usa `maven.compiler.release` 17). Verifique com `java -version`.
- **Apache Maven 3.8 ou superior**. Verifique com `mvn -v`.
- **Git**, para clonar o repositório.

### 1. Clonar o repositório

```bash
git clone https://github.com/maaelzito/PlayerDeMusicaJava.git
cd PlayerDeMusicaJava
```

### 2. Compilar o projeto

```bash
mvn clean compile
```

### 3. Executar os testes (JUnit 5)

```bash
mvn test
```

Executa 43 testes: 6 da fila, 12 da lista, 7 da pilha e 18 do `PlayerService`.

### 4. Executar a aplicação

Execute a partir da **raiz do projeto**, depois de compilar:

```bash
java -cp target/classes player.main.Main
```

**Windows:** se os acentos aparecerem errados no terminal, use:

```bash
java -Dfile.encoding=UTF-8 -cp target/classes player.main.Main
```

ou rode `chcp 65001` no CMD antes de executar.

## Estrutura do Projeto

```text
PlayerDeMusicaJava/
├── README.md
├── pom.xml
├── dados/
│   └── exemplo.csv
├── docs/
│   ├── relatorio.pdf
│   └── slides.pdf
└── src/
    ├── main/java/player/
    │   ├── estruturas/   (Lista, Pilha, Fila, EstruturaVaziaException)
    │   ├── modelo/       (ArquivoAudio, Musica)
    │   ├── servico/      (PlayerService, Menu)
    │   └── main/Main.java
    └── test/java/player/
        ├── estruturas/   (ListaTest, PilhaTest, FilaTest)
        └── servico/      (PlayerServiceTest)
```

## Formato do arquivo de dados

O arquivo `dados/exemplo.csv` traz 17 faixas de exemplo. Ele usa **ponto e vírgula (`;`)** como separador, codificação **UTF-8**, e a primeira linha é o cabeçalho:

| Coluna | Descrição |
| :--- | :--- |
| `nome` | Título da música (obrigatório) |
| `artista` | Nome do artista (se vazio, vira `"artista desconhecido"`) |
| `album` | Nome do álbum (se vazio, vira `"album desconhecido"`) |
| `duracaoSegundos` | Duração em segundos, inteiro maior que zero |

Exemplo:

```csv
nome;artista;album;duracaoSegundos
Bohemian Rhapsody;Queen;A Night at the Opera;354
```

**Observações:**

- A prévia do GitHub mostra o aviso "No commas found" porque ela espera vírgula como separador. O arquivo está correto.
- O programa **não carrega o CSV automaticamente**. Para usar as músicas de exemplo, cadastre-as pela opção 1 do menu.

## Roteiro Rápido de Uso

Ao iniciar o programa (`player.main.Main`), o sistema exibe no cabeçalho qual música está tocando no momento e apresenta o menu interativo no terminal com as seguintes opções:

- **1** - Adicionar música à playlist (informando título, artista, álbum e duração em segundos)
- **2** - Remover música da playlist (pela posição)
- **3** - Listar playlist
- **4** - Ver duração total da playlist
- **5** - Adicionar música da playlist à fila
- **6** - Adicionar todas as músicas da playlist à fila
- **7** - Tocar próxima música da fila
- **8** - Ver fila de reprodução
- **9** - Voltar para música anterior (Histórico)
- **10** - Ver histórico de músicas tocadas

As posições da playlist começam em **0**, como aparece na listagem.

### Exemplo de sessão

1. Opção **1**, três vezes: cadastra as músicas A, B e C. Por exemplo, título `Imagine`, artista `John Lennon`, álbum `Imagine`, duração `187`.
2. Opção **3**: confere a playlist. Opção **4**: mostra a duração total.
3. Opção **6**: enfileira a playlist inteira. Opção **8**: mostra a fila.
4. Opção **7**, duas vezes: toca A e depois B. A música aparece em "TOCANDO AGORA".
5. Opção **10**: o histórico mostra A. Opção **9**: volta para A.

Entradas inválidas são tratadas: texto no lugar de um número pede o valor de novo, e operações impossíveis (fila vazia, histórico vazio, posição fora do intervalo) geram mensagem de erro.

Para detalhamento técnico, análise de complexidade e diagrama de classes, consulte [`docs/relatorio.pdf`](docs/relatorio.pdf) e [`docs/slides.pdf`](docs/slides.pdf).

## Uso de IA

O grupo utilizou ferramentas de IA generativa (Claude e Gemini) como apoio durante o projeto, principalmente para:

- agilizar a construção inicial do repositório (estrutura de pastas e configuração do projeto)
- corrigir erros de código sem precisar consultar a documentação a cada dúvida
- otimizar trechos de código e tratamento de exceções já escritos
- discutir a divisão das estruturas de dados (onde usar lista, pilha e fila)
- organizar a estrutura e a redação do README, do relatório técnico e dos slides de apresentação
- sugerir o formato do arquivo `dados/exemplo.csv` e revisar os testes

A implementação das estruturas de dados, das classes e dos testes foi feita e revisada pelos integrantes do grupo, que são capazes de explicar e justificar todo o código entregue. O conteúdo da documentação foi conferido contra o código final.
