package player.modelo;

public abstract class ArquivoAudio {
    private final String nome;
    private final int  duracaoSegundos;

    public ArquivoAudio(String nome, int duracaoSegundos){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Erro: O nome do arquivo não pode estar em branco.");
        }
        if(duracaoSegundos <= 0){
            throw new IllegalArgumentException("Erro: A duração do áudio deve ser ao menos 1 segundo.");
        }
        this.nome = nome.trim();
        this.duracaoSegundos = duracaoSegundos;
    }

    /*Se você que está programando o Menu achar que é pertinete, adicione um setNome() pra mudar o nome do arquivo e retira o "final" de nome (não sei por que a gente teria isso num player de música)*/
    public String getNome(){
        return nome;
    }

    public int getDuracaoSegundos(){
        return duracaoSegundos;
    }

    public abstract String descricao();
}
