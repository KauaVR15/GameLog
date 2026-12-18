package sistema.game;

public class Jogo {

    private static int contadorId = 1;

    private int id;
    private String titulo;
    private String desenvolvedora;
    private String plataforma;
    private String anoLancamento;
    private Double horasCampanha;
    private Status status;
    private String anotacao;

    public Jogo(){}

    public Jogo(String titulo, String desenvolvedora, String plataforma
                , String anoLancamento, Double horasCampanha, String anotacao){

        this.id = contadorId++;
        this.titulo = titulo;
        this.desenvolvedora = desenvolvedora;
        this.plataforma = plataforma;
        this.anoLancamento = anoLancamento;
        this.horasCampanha = horasCampanha;
        this.status = Status.Backlog;
        this.anotacao = anotacao;
    }

    public Jogo(int id, String titulo, String desenvolvedora, String plataforma
            , String anoLancamento, Double horasCampanha, Status status, String anotacao){

        this.id = id;
        this.titulo = titulo;
        this.desenvolvedora = desenvolvedora;
        this.plataforma = plataforma;
        this.anoLancamento = anoLancamento;
        this.horasCampanha = horasCampanha;
        this.status = status;
        this.anotacao = anotacao;

        if(id >= contadorId){
            contadorId = id + 1;
        }
    }

    public int getId(){
        return id;
    }

    public String getTitulo(){
        return titulo;
    }

    public void setTitulo(String titulo){
        if(titulo == null || titulo.isBlank()){
            throw new IllegalArgumentException("Título não pode ser vazio.");
        }
        this.titulo = titulo.trim();
    }

    public String getDesenvolvedora(){
        return desenvolvedora;
    }

    public void setDesenvolvedora(String desenvolvedora){
        if(desenvolvedora == null || desenvolvedora.isBlank()){
            throw new IllegalArgumentException("Desenvolvedora não pode ser vazio.");
        }
        this.desenvolvedora = desenvolvedora.trim();
    }

    public String getPlataforma(){
        return plataforma;
    }

    public void setPlataforma(String plataforma){
        this.plataforma = plataforma;
    }

    public String getAnoLancamento(){
        return anoLancamento;
    }

    public void setAnoLancamento(String anoLancamento){
        this.anoLancamento = anoLancamento;
    }

    public Double getHorasCampanha(){
        return horasCampanha;
    }

    public void setHorasCampanha(Double horasCampanha){
        this.horasCampanha = horasCampanha;
    }

    public Status getStatus(){
        return status;
    }

    public void setStatus(Status status){
        this.status = status;
    }

    public String getAnotacao(){
        return anotacao;
    }

    public void setAnotacao(String anotacao){
        this.anotacao = anotacao;
    }

    public String toString(){
        return  "|" + titulo + "\n|Desenvolvedora: " + desenvolvedora + "\n|Plataforma: " + plataforma + "\n|Campanha: " + horasCampanha + "\n|Data de lançamento: " +
                anoLancamento + "\n|Status: " + status + "\n|Notas: " + anotacao;

    }

    public String toCsv(){
        return id + ";" + titulo + ";" + desenvolvedora + ";" + plataforma + ";" +
                anoLancamento + ";" + horasCampanha + ";" + status.toString() + ";" + anotacao + ";";
    }

    public String menu(){
        return "|" + id + "- " + titulo + " | " + status;
    }

}
