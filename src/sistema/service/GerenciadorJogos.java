package sistema.service;

import sistema.game.Jogo;
import sistema.game.Status;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GerenciadorJogos {

    private List<Jogo> listaJogos = new ArrayList<>();
    private static final String ARQUIVO_CSV = "gamelog.csv";

    public GerenciadorJogos(){
        carregarCsv();
    }

    public void salvarCsv(){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_CSV))){

            writer.write("id;titulo;desenvolvedora;plataforma;anoLancamento;horasCampanha;status;anotacao");
            writer.newLine();

            for(Jogo jogo : listaJogos){
                writer.write(jogo.toCsv());
                writer.newLine();
            }
            System.out.println("Tarefas salvas em: " + ARQUIVO_CSV);
        }catch(IOException e){
            System.out.println("Erro ao salvar arquivo CSV: " + e.getMessage());
        }
    }

    public void carregarCsv(){
        File arquivo = new File(ARQUIVO_CSV);

        if(!arquivo.exists()){
            return;
        }

        try(BufferedReader reader = new BufferedReader(new FileReader(ARQUIVO_CSV))){
            String linha = reader.readLine();

            while((linha = reader.readLine()) != null){
                if(linha.isBlank()) continue;

                String[] dados = linha.split( ";", -1);
                int id = Integer.parseInt(dados[0]);
                String titulo = dados[1];
                String desenvolvedora = dados[2];
                String plataforma = dados[3];
                String anoLancamento = dados[4];
                Double horasCampanha = Double.parseDouble(dados[5]);
                Status status = Status.valueOf(dados[6]);
                String anotacao = dados[7];

                Jogo jogoCarregado = new Jogo(id, titulo, desenvolvedora, plataforma, anoLancamento,
                                    horasCampanha, status, anotacao);
                listaJogos.add(jogoCarregado);
            }
        }catch (IOException | IllegalArgumentException e){
            System.out.println("Erro ao carregar o arquivo CSV" + e.getMessage());
        }
    }

    public void adicionarJogo(String titulo, String desenvolvedora, String plataforma
            , String anoLancamento, Double horasCampanha, String anotacao){

        if(titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }

        Jogo novoJogo = new Jogo(titulo, desenvolvedora, plataforma, anoLancamento, horasCampanha, anotacao);
        listaJogos.add(novoJogo);
        System.out.println("Jogo adicionado com sucesso.");

    }

    public boolean listarJogos(){
        if(listaJogos == null || listaJogos.isEmpty()){
            System.out.println("Nenhum jogo listado no momento.");
            return false;
        }

        for(Jogo jogo : listaJogos){
            System.out.println(jogo.menu());
        }
        return true;
    }

    public boolean filtroWishlist(){
        if(listaJogos == null || listaJogos.isEmpty()){
            System.out.println("Nenhum jogo listado no momento.");
            return false;
        }

        for(Jogo jogo : listaJogos){
            if(jogo.getStatus() == Status.Wishlist){
                System.out.println(jogo.menu());
            }
        }
        return true;
    }

    public void menuFiltro(int escolha){
        if(listaJogos == null || listaJogos.isEmpty()){
            System.out.println("A lista está vazia!");
            return;
        }

        Status statusFiltro;       //Variavel que vai receber os valores pelo switch para depois comparar no for
        switch(escolha){
            case 1:
                statusFiltro = Status.Jogando;
                break;

            case 2:
                statusFiltro = Status.Completado;
                break;

            case 3:
                statusFiltro = Status.Pausado;
                break;

            case 4:
                statusFiltro = Status.Abandonado;
                break;

            case 5:
                statusFiltro = Status.Backlog;
                break;

            default:
                System.out.println("Digite uma opção válida!");
                return;
        }

        boolean encontrou = false;
        for(Jogo jogo : listaJogos){
            if(jogo.getStatus() == statusFiltro){
                System.out.println(jogo.menu());
                encontrou = true;
            }

            }
        if(!encontrou){
            System.out.println("Não há jogos com esse status");
        }
    }

    public void filtroHoras(Double horas){ //Exibe todos os jogos que possuem um tempo de campanha em horas inferior ao valor inserido
        if(listaJogos == null || listaJogos.isEmpty()){
            System.out.println("A lista está vazia!");
            return;
        }

        for (Jogo jogo : listaJogos) {
            if (jogo.getHorasCampanha() <= horas) {
                System.out.println(jogo.menu() + " | Horas: " + jogo.getHorasCampanha());
            }
        }
    }

    public void escolhaJogo(int id){
        if(listaJogos == null || listaJogos.isEmpty()){
            System.out.println("A lista está vazia!");
            return;
        }

        for (Jogo jogo : listaJogos) {
            if (id == jogo.getId()) {
                System.out.println(jogo);
                return;
            }
        }
        System.out.println("ERRO! ID inválido ou inexistente!");
    }

    public void removerJogo(int id) {
        boolean removido = listaJogos.removeIf(jogo -> jogo.getId() == id);
        if (removido) {
            System.out.println("Jogo removido com sucesso!");
        }else{
            System.out.println("Nenhum jogo encontrado com ID fornecido!");
        }
    }

    public void colocarStatus(int id, int escolha){
        for(Jogo jogo : listaJogos){
            if(id == jogo.getId()){

                switch(escolha){

                    case 1:
                        jogo.setStatus(Status.Jogando);
                        System.out.println("Status 'Jogando' adicionado com sucesso!");
                        return;

                    case 2:
                        jogo.setStatus(Status.Pausado);
                        System.out.println("Status 'Pausado' adicionado com sucesso!");
                        return;

                    case 3:
                        jogo.setStatus(Status.Completado);
                        System.out.println("Status 'Completado' adicionado com sucesso!");
                        return;

                    case 4:
                        jogo.setStatus(Status.Abandonado);
                        System.out.println("Status 'Abandonado' adicionado com sucesso!");
                        return;

                    case 5:
                        jogo.setStatus(Status.Wishlist);
                        System.out.println("Status 'Wishlist' adicionado com sucesso!");
                        return;

                    case 6:
                        jogo.setStatus(Status.Backlog);
                        System.out.println("Status 'Backlog' adicionado com sucesso!");
                        return;

                    case 0:
                        return;

                    default:
                        System.out.println("Opção de status inválida!");
                        return;
                }
            }else{
                System.out.println("Nenhum jogo encontrado com o ID fornecido!");
            }
        }
    }
}