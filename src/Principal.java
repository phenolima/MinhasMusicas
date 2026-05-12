import br.com.alura.minhasmusicas.modelos.MinhaFavorita;
import br.com.alura.minhasmusicas.modelos.Musica;
import br.com.alura.minhasmusicas.modelos.Podcast;

public class Principal {
    public static void main(String[] args) {
        Musica musica = new Musica();
        musica.setArtista("Djavan");
        musica.setTitulo("Oceano");

        for (int i = 0; i < 5000; i++) {
            musica.reproduz();
        }
        for (int i = 0; i < 40000; i++) {
            musica.curte();
        }

        Podcast podcast = new Podcast();
        podcast.setTitulo("Flow Podcast");
        podcast.setHost("Igor 3K");

        for (int i = 0; i < 3000; i++) {
            podcast.reproduz();
        }
        for (int i = 0; i < 1500; i++) {
            podcast.curte();
        }

        MinhaFavorita minhaFavorita = new MinhaFavorita();
        minhaFavorita.inclui(podcast);
        minhaFavorita.inclui(musica);
    }
}
