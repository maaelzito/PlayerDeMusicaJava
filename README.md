# PlayerDeMusicaJava

Aplicação em Java para gerenciamento e reprodução interativa de playlists, desenvolvida como projeto final da disciplina de Estrutura de Dados.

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

### 4. Executar a aplicação

Execute sempre a partir da **raiz do projeto**, para que o caminho `dados/exemplo.csv` seja encontrado.

```bash
java -cp target/classes player.main.Main
```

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
        ├── estruturas/   (ListaTest, PilhaTeste, FilaTeste)
        └── servico/
```

## Formato do arquivo de dados

O arquivo `dados/exemplo.csv` usa **ponto e vírgula (`;`)** como separador, codificação **UTF-8**, e a primeira linha é o cabeçalho:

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

## Roteiro Rápido de Uso

Ao iniciar o programa (`player.main.Main`), o sistema exibe no cabeçalho qual música está tocando no momento e apresenta o menu interativo no terminal com as seguintes opções:

- **1** - Adicionar música à playlist (informando título, artista, álbum e duração em segundos)
- **2** - Remover música da playlist
- **3** - Listar playlist
- **4** - Ver duração total da playlist
- **5** - Adicionar música da playlist à fila
- **6** - Adicionar todas as músicas da playlist à fila
- **7** - Tocar próxima música da fila
- **8** - Ver fila de reprodução
- **9** - Voltar para música anterior (Histórico)
- **10** - Ver histórico de músicas tocadas

Para detalhamento técnico, análise de complexidade e diagrama de classes, consulte `docs/relatorio.pdf` e `docs/slides.pdf`.

## Uso de IA

O grupo utilizou ferramentas de IA generativa (Claude e Gemini) como apoio durante o projeto, principalmente para:

- agilizar a construção inicial do repositório (estrutura de pastas e configuração do projeto)
- corrigir erros de código sem precisar consultar a documentação a cada dúvida
- otimizar trechos de código e tratamento de exceções já escritos
- discutir a divisão das estruturas de dados (onde usar lista, pilha e fila)
- organizar a estrutura do README, do relatório técnico e dos slides de apresentação
- sugerir o formato do arquivo `dados/exemplo.csv`

A implementação das estruturas de dados, das classes e dos testes foi feita e revisada pelos integrantes do grupo, que são capazes de explicar e justificar todo o código entregue.
