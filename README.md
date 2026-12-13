# PlayerDeMusicaJava

Aplicação em Java para gerenciamento e reprodução interativa de playlists, desenvolvida como projeto final da disciplina de Estrutura de Dados.

## Integrantes
* Emily Damasceno Guimarães - Matrícula:`202606840033`
* Gulia Coelho Conceição - Matrícula:`202606840013`
* Letícia Campos dos Anjos - Matrícula:`202606840017`
* Marcos Daniel Cavalleiro de Macedo dos Santos Reis - Matrícula:`202606840007`
* Sophia Allana de Sousa da Silva - Matrícula:`202606840046`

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
java -cp target/classes player.app.Main
```

## Estrutura do Projeto

```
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
    │   ├── servico/
    │   └── app/Main.java
    └── test/java/player/
        ├── estruturas/
        └── servico/
```

## Formato do arquivo de dados

O arquivo `dados/exemplo.csv` usa **ponto e vírgula (`;`)** como separador, codificação **UTF-8**, e a primeira linha é o cabeçalho:

| Coluna | Descrição |
|---|---|
| `nome` | Título da música (obrigatório) |
| `artista` | Nome do artista (se vazio, vira "artista desconhecido") |
| `album` | Nome do álbum (se vazio, vira "album desconhecido") |
| `duracaoSegundos` | Duração em segundos, inteiro maior que zero |

Exemplo:

```
nome;artista;album;duracaoSegundos
Bohemian Rhapsody;Queen;A Night at the Opera;354
```

## Roteiro Rápido de Uso

Ao iniciar o programa (`Main.java`), o sistema carrega automaticamente o acervo inicial a partir de `dados/exemplo.csv` (ou permite importar outro arquivo via menu). Utilize o menu interativo no terminal, digitando o número da opção desejada:

- **1** - Listar músicas da playlist atual
- **2** - Adicionar nova música (informando título, artista, álbum e duração)
- **3** - Avançar para a próxima música / Voltar para a anterior
- **4** - Adicionar música à fila de reprodução ("Tocar a seguir")
- **5** - Buscar música por título ou artista
- **6** - Remover música da playlist
- **0** - Encerrar o programa

Para detalhamento técnico, análise de complexidade e diagrama de classes, consulte `docs/relatorio.pdf` e `docs/slides.pdf`.

## Uso de IA

O grupo utilizou ferramentas de IA generativa (Claude) como apoio durante o projeto, principalmente para:

- agilizar a construção inicial do repositório (estrutura de pastas e configuração do projeto)
- corrigir erros de código sem precisar consultar a documentação a cada dúvida
- otimizar trechos de código já escritos
- discutir a divisão das estruturas de dados (onde usar lista, pilha e fila);
- organizar a estrutura do README e do relatório técnico;
- sugerir o formato do arquivo `dados/exemplo.csv`.

A implementação das estruturas de dados, das classes e dos testes foi feita e revisada pelos integrantes do grupo, que são capazes de explicar e justificar todo o código entregue.
