package br.com.alura.minhasmusicas.modelos;

public class MinhaFavorita {
    public void inclui(Audio audio){
        if (audio.getClassificacao() ==5){
            System.out.println("Esse é sucesso, é o mais bem avaliada do momento!!!");
        }else {
            System.out.println("Boa escolha!");
        }
    }
}
