package sistema.main;

import sistema.game.Jogo;
import sistema.service.GerenciadorJogos;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ProgramaPrincipal {

    public static void main(String[] args){

        Scanner scan = new Scanner(System.in);
        GerenciadorJogos gerenciador = new GerenciadorJogos();
        boolean rodando = true;

        while(rodando){

            System.out.println("======================GameLog======================");
            System.out.println("""
                    |1. Adicionar novo\s
                    |2. Listar todos os jogos\s
                    |3. Wishlist
                    |4. Filtros por Status\s
                    |5. Filtros por Horas\s
                    |6. Editar Status\s
                    |7. Remover\s
                    |8. Salvar Arquivo Csv\s
                    |0. Sair""");

            int opcao = scan.nextInt();
            scan.nextLine();

            switch(opcao){

                case 1:
                    System.out.println("Digite o titulo da jogo: ");
                    String titulo = scan.nextLine();

                    System.out.println("Digite a desenvolvedora: ");
                    String desenvolvedora = scan.nextLine();

                    System.out.println("Digite a plataforma: ");
                    String plataforma = scan.nextLine();

                    System.out.println("Digite o ano de lançamento: ");
                    String anoLancamento = scan.nextLine();

                    System.out.println("Digite horas da campanha: ");
                    Double campanha = scan.nextDouble();
                    scan.nextLine();

                    System.out.println("Digite sua anotação: ");
                    String anotacao = scan.nextLine();

                    gerenciador.adicionarJogo(titulo, desenvolvedora, plataforma
                            , anoLancamento, campanha, anotacao);

                    break;

                case 2:
                    System.out.println("======================Biblioteca======================");

                    try {
                        gerenciador.listarJogos();

                        System.out.println("Digite o ID de qual jogo deseja ver detalhes ou '0' para sair");
                        int idJogo = scan.nextInt();
                        scan.nextLine();

                        if (idJogo == 0) {
                            break;
                        }

                        gerenciador.escolhaJogo(idJogo);
                    }catch(InputMismatchException e){
                        System.out.println("ERRO! Digite apenas números válidos para o ID.");
                        scan.nextLine();
                    }
                    break;

                case 3:

                    System.out.println("================Lista de desejo====================");

                    gerenciador.filtroWishlist();
                    break;

                case 4:

                    System.out.println("======================Filtros======================");
                    System.out.println("""
                                |1. Jogando\s
                                |2. Completado\s
                                |3. Pausado\s
                                |4. Abandonado\s
                                |5. Backlog""");
                    System.out.println("Escolha o filtro:");

                    try {
                        int escolhaFiltro = scan.nextInt();
                        scan.nextLine();
                        gerenciador.menuFiltro(escolhaFiltro);
                    }catch (InputMismatchException e){
                        System.out.println("ERRO! Digite apenas números válidos para o ID.");
                        scan.nextLine();
                    }
                    break;


                case 5:

                    System.out.println("======================Filtros======================");
                    System.out.println("|Digite ate que hora vc quer filtrar: ");

                    try{
                        Double valorHoras = scan.nextDouble();

                        gerenciador.filtroHoras(valorHoras);
                    }catch(InputMismatchException e){
                        System.out.println("ERRO! Digite um valor válido");
                        scan.nextLine();
                }
                    break;

                case 6:

                    System.out.println("======================Status======================");
                    if(!gerenciador.listarJogos()){
                        break;
                    }

                    System.out.println("Digite o ID do jogo que vc deseja adicionar um status ou '0' para sair: ");

                    try {
                        int idStatus = scan.nextInt();
                        scan.nextLine();

                        if(idStatus == 0){
                            break;
                        }

                        System.out.println("""
                                |Escolha: 
                                |1. Jogando\s
                                |2. Pausado\s
                                |3. Completado\s
                                |4. Abandonado\s
                                |5. Wishlist\s
                                |6. Backlog""");

                        int escolhaStatus = scan.nextInt();
                        scan.nextLine();

                        gerenciador.colocarStatus(idStatus, escolhaStatus);
                    }catch (InputMismatchException e){
                        System.out.println("ERRO! Digite apenas números válidos para o ID.");
                        scan.nextLine();
                    }

                    break;

                case 6:
                    System.out.println("======================Remover======================");

                    if(!gerenciador.listarJogos()){
                        break;
                    }

                    System.out.println("Digite o ID do jogo que deseja remover ou '0' para sair: ");
                    int escolhaRemover = scan.nextInt();
                    scan.nextLine();

                    if(escolhaRemover == 0){
                        break;
                    }else {
                        try {
                            int idRemover = escolhaRemover;
                            gerenciador.removerJogo(idRemover);
                        } catch (InputMismatchException e) {
                            System.out.println("ERRO! Digite apenas números válidos para o ID.");
                            scan.nextLine();
                        }
                        break;
                    }

                case 7:
                    gerenciador.salvarCsv();
                    break;

                case 0:
                    gerenciador.salvarCsv();
                    System.out.println("Fechando....");
                    rodando = false;
                    break;
            }
        }
    }
}


/*
Filtro para cada um dos status
Filtro de horas de campanha

 */