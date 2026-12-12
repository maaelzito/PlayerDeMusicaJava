package player.modelo;

public class Musica extends ArquivoAudio {
    private final String artista;
    private final String album;
    
    public Musica(String nome, String artista, String album, int duracaoSegundos){
        super(nome, duracaoSegundos);
        if(artista == null || artista.isBlank()){
            this.artista = "artista desconhecido";
        }
        else{
            this.artista = artista.trim();
        }
        if(album == null || album.isBlank()){
            this.album = "album desconhecido";
        }
        else{ 
            this.album = album.trim();
        }
    }

    public String getArtista(){
        return artista;
    }

    public String getAlbum(){
        return album;
    }

    @Override
    public String descricao(){
        return getNome() + " - " + getArtista() + " em: " + getAlbum();
    }
}
