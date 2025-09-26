class Professor {
    String nome;

    Professor(String nome) {
        this.nome = nome;
    }
}

class GrupoPesquisa {
    String idCNPq;
    String nome;
    String descricao;
    String tema;
    String area;
    Professor professorLider;
    String dataCriacao;
    String dataExpiracao;

    GrupoPesquisa(String idCNPq, String nome, String descricao,
                  String tema, String area, Professor professorLider,
                  String dataCriacao, String dataExpiracao) {
        this.idCNPq = idCNPq;
        this.nome = nome;
        this.descricao = descricao;
        this.tema = tema;
        this.area = area;
        this.professorLider = professorLider;
        this.dataCriacao = dataCriacao;
        this.dataExpiracao = dataExpiracao;
    }

    void mostrarInfo() {
        System.out.println("Grupo: " + nome);
        System.out.println("ID: " + idCNPq);
        System.out.println("Descrição: " + descricao);
        System.out.println("Tema: " + tema);
        System.out.println("Área: " + area);
        System.out.println("Professor Líder: " + professorLider.nome);
        System.out.println("Data de Criação: " + dataCriacao);
        System.out.println("Data de Expiração: " + dataExpiracao);
        System.out.println("-------------------------------");
    }
}

public class Principal {
    public static void main(String[] args) {
        Professor p1 = new Professor("Maria Silva");
        Professor p2 = new Professor("João Souza");

        GrupoPesquisa gpia = new GrupoPesquisa(
            "CNPQ001", "Grupo de IA", "Pesquisa em Inteligência Artificial",
            "Redes Neurais", "Exatas", p1,
            "01/01/2023", "01/01/2026"
        );

        GrupoPesquisa gped= new GrupoPesquisa(
            "CNPQ002", "Grupo de Educação", "Estudos em métodos de ensino",
            "Educação Básica", "Humanas", p2,
            "02/02/2024", "02/02/2027"
        );

        gpia.mostrarInfo();
        gped.mostrarInfo();
    }
}