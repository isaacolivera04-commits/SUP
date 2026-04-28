import java.util.Scanner;
import java.util.ArrayList;

class Livro{
    String titulo;
    String autor;
    String Genero;
    int anoPublicacao;
    int identificador;
    boolean disponivel;

    public Livro(String titulo, String autor, String genero, int anoPublicacao, int identificador) {
        this.titulo = titulo;
        this.autor = autor;
        this.Genero = genero;
        this.anoPublicacao = anoPublicacao;
        this.identificador = identificador;
        this.disponivel = true;
    }
}

class Usuario{
    String nome;
    String cpf;
    int idUsuario;

    public Usuario(String nome, String cpf, int idUsuario) {
        this.nome = nome;
        this.cpf = cpf;
        this.idUsuario = idUsuario;
    }
}

public class BibliotecaSenac {

    public static void main(String[] args) {
       
        Scanner leitor = new Scanner(System.in);
        var livros = new ArrayList<Livro>();
        ArrayList<Usuario> usuarios = new ArrayList<>();
        int opcao = 0;

        while (opcao != 6) { 
            System.out.println("\n--- SISTEMA DE BIBLIOTECA ---");
            System.out.println("1- Cadastrar Livro:");
            System.out.println("2- Cadastrar Usuário:");
            System.out.println("3- Emprestar Livro:");
            System.out.println("4- Devolver Livro:");
            System.out.println("5- Listar Livros:");
            System.out.println("6- Sair");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Título:");
                    String titulo = leitor.nextLine();
                    System.out.println("Autor:");
                    String autor = leitor.nextLine();
                    System.out.println("Gênero:");
                    String genero = leitor.nextLine();
                    System.out.println("Ano de Publicação:");
                    int anoPublicacao = leitor.nextInt();
                    System.out.println("Código:");
                    int codigo = leitor.nextInt();
                    leitor.nextLine();
                    livros.add(new Livro(titulo, autor, genero, anoPublicacao, codigo));
                    System.out.println("Livro cadastrado!");
                    break;

                case 2:
                    System.out.println("Nome do Usuário:");
                    String nomeU = leitor.nextLine();
                    System.out.println("CPF:");
                    String doc = leitor.nextLine();
                    System.out.println("ID do Usuário:");
                    int idUsuario = leitor.nextInt();
                    leitor.nextLine(); 
                    usuarios.add(new Usuario(nomeU, doc, idUsuario));
                    System.out.println("Usuário cadastrado!");
                    break;

                case 3: // Emprestar Livro [cite: 85]
                    System.out.println("Digite o código do livro para emprestar:");
                    int codBusca = leitor.nextInt();
                    for (Livro l : livros) {
                    if (l.identificador == codBusca) {
                    if (l.disponivel) {
                    l.disponivel = false;
                    System.out.println("Empréstimo realizado com sucesso!");
                    } else {
                    System.out.println("Este livro já está emprestado!");
                            }
                        }
                    }
                    break;

                case 4: // Devolver Livro [cite: 86]
                    System.out.println("Digite o código do livro para devolver:");
                    String codDev = leitor.nextLine();
                    for (Livro l : livros) {
                        if (l.identificador == Integer.parseInt(codDev)) {
                            l.disponivel = true;
                            System.out.println("Livro devolvido!");
                        }
                    }
                    break;

                case 5: // Listar Livros [cite: 87]
                    System.out.println("--- Lista de Livros ---");
                    for (Livro l : livros) {
                        System.out.println("Título: " + l.titulo + " | Status: " + (l.disponivel ? "Livre" : "Emprestado"));
                    }
                    break;
            }
        }
    }
}
