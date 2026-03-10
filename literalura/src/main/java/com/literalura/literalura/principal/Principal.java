package com.literalura.literalura.principal;

public class Principal {
    Scanner leitura = new Scanner(System.in);

    private ConsumoAPI consumo = new ConsumoAPI();
    private ConverteDados conversor = new ConverteDados();

    private final String URL = "https://gutendex.com/books/?search=";

    private LivroRepository livroRepository;
    private AutorRepository autorRepository;

    public Principal(LivroRepository livroRepository, AutorRepository autorRepository){
        this.livroRepository=livroRepository;
        this.autorRepository=autorRepository;
    }

    public void exibeMenu(){

        int opcao=-1;

        while(opcao!=0){

            System.out.println("""
                    
                    ===== CATÁLOGO DE LIVROS =====
                    
                    1 - Buscar livro pelo título
                    2 - Listar livros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos em determinado ano
                    5 - Listar livros por idioma
                    
                    0 - Sair
                    
                    """);

            opcao=leitura.nextInt();
            leitura.nextLine();

            switch(opcao){

                case 1 -> buscarLivro();
                case 2 -> listarLivros();
                case 3 -> listarAutores();
                case 4 -> autoresVivos();
                case 5 -> livrosPorIdioma();
            }

        }
    }

    private void buscarLivro(){

        System.out.println("Digite o nome do livro:");

        var titulo=leitura.nextLine();

        var json=consumo.obterDados(URL+titulo.replace(" ","+"));

        DadosResposta resposta=
                conversor.obterDados(json,DadosResposta.class);

        DadosLivro dadosLivro=resposta.resultados().get(0);

        DadosAutor dadosAutor=dadosLivro.autores().get(0);

        Optional<Autor> autorExistente=
                autorRepository.findByNome(dadosAutor.nome());

        Autor autor=autorExistente.orElseGet(() ->

                autorRepository.save(
                        new Autor(
                                dadosAutor.nome(),
                                dadosAutor.nascimento(),
                                dadosAutor.morte()
                        )

                ));

        Livro livro=new Livro(

                dadosLivro.titulo(),
                dadosLivro.idiomas().get(0),
                dadosLivro.downloads(),
                autor
        );

        livroRepository.save(livro);

        System.out.println("Livro salvo com sucesso!");
    }

    private void listarLivros(){

        List<Livro> livros=livroRepository.findAll();

        livros.forEach(System.out::println);
    }

    private void listarAutores(){

        List<Autor> autores=autorRepository.findAll();

        autores.forEach(System.out::println);
    }

    private void autoresVivos(){

        System.out.println("Digite o ano:");

        int ano=leitura.nextInt();

        autorRepository.findAll()
                .stream()
                .filter(a -> a.vivoNoAno(ano))
                .forEach(System.out::println);
    }

    private void livrosPorIdioma(){

        System.out.println("""
                en - Inglês
                pt - Português
                es - Espanhol
                fr - Francês
                """);

        String idioma=leitura.nextLine();

        livroRepository.findByIdioma(idioma)
                .forEach(System.out::println);
    }

}
