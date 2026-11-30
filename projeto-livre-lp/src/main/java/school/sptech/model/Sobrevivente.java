package school.sptech.model;

public class Sobrevivente {

    private int id;
    private String nome;
    private int idade;
    private String profissao;
    private int nivelExperiencia;
    private String localizacao;
    private String status;

    public Sobrevivente() {
    }

    public Sobrevivente(String nome, int idade, String profissao, int nivelExperiencia,
                        String localizacao, String status) {
        this.nome = nome;
        this.idade = idade;
        this.profissao = profissao;
        this.nivelExperiencia = nivelExperiencia;
        this.localizacao = localizacao;
        this.status = status;
    }

    public Sobrevivente(int id, String nome, int idade, String profissao, int nivelExperiencia,
                        String localizacao, String status) {
        this(nome, idade, profissao, nivelExperiencia, localizacao, status);
        this.id = id;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getProfissao() { return profissao; }
    public void setProfissao(String profissao) { this.profissao = profissao; }

    public int getNivelExperiencia() { return nivelExperiencia; }
    public void setNivelExperiencia(int nivelExperiencia) { this.nivelExperiencia = nivelExperiencia; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return "[" + id + "] " + nome + " | " + idade + " anos | " + profissao
                + " | nível " + nivelExperiencia + " | local: " + localizacao
                + " | status: " + status;
    }
}
