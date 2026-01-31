package com.santi.LiteAlura.main;

import com.santi.LiteAlura.model.*;
import com.santi.LiteAlura.repository.AuthorRepository;
import com.santi.LiteAlura.repository.BookRepository;
import com.santi.LiteAlura.service.ApiService;
import com.santi.LiteAlura.service.ConvertData;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.*;
import java.util.stream.Collectors;

public class Menu {

    //Variables
    private final Scanner scanner = new Scanner(System.in);
    private ApiService apiService = new ApiService();
    private ConvertData convertData = new ConvertData();
    private String url = "https://gutendex.com/books/";
    private BookRepository bookRepository;
    private AuthorRepository authorRepository;

    //Constructor
    public Menu(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    //Metodo que muestra el menu y ejecuta las acciones
    public void showMenu() {


        byte choice = -1;
        while (choice != 0) { // mientras sea diferente de 0 se seguira ejecutando
            System.out.println("""
                    ---------------
                    Selecciona la accion que deseas ejecutar de acuerdo a su numero:
                    1- buscar libro por titulo
                    2- listar libros registrados
                    3- listar autores registrados
                    4- listar autores vivos en un determinado año
                    5- listar libros por idioma
                    0- salir
                    """);

            try{
                choice = scanner.nextByte();
                scanner.nextLine();
                switch (choice) {
                    case (1):
                        searchBookByTitle();
                        break;
                    case (2):
                        registeredBooks();
                        break;
                    case (3):
                        searchAuthors();
                        break;
                    case (4):
                        authorsInDeterminatedTime();
                        break;
                    case (5):
                        searchBookByLanguage();
                        break;
                    case (0):
                        System.out.println("Gracias por utilizar nuestros servicios!!");
                        break;
                    default:
                        System.out.println("Opcion no disponible");
                        break;
                }
            }catch(InputMismatchException e){
                    System.out.println("Entrada inválida, por favor ingresa un número.");
                    scanner.nextLine();
                }

            }
        }

    private void authorsInDeterminatedTime() { //Funcion para encontrar y mostrar los autores vivos en determinado año
        try{
            System.out.println("Digita el año en el cual los autores que deseas buscar estaban vivos");
            var year = scanner.nextInt();

            authorRepository.findByBirthYearLessThanEqualAndDeathYearGreaterThanEqual(year,year)
                    .forEach(System.out::println);
        }
        catch (InputMismatchException e){
            System.out.println("Entrada inválida, por favor ingresa un número.");
            scanner.nextLine();
        }

    }

    public void searchBookByTitle(){ //Funcion para buscar y agregar libro a la base de datos

            System.out.println("Digita el libro que deseas buscar"); //Interactuando con el usuario
            var search = scanner.nextLine();

            var apiResponse = apiService.connection(url); //Conexion a la api

            var data = convertData.getData(apiResponse, Books.class); //Llevando los resultados al record Books

            List<BookData> books = new ArrayList<>(data.booksData()); //Creando  lista de BookData para los resultados

            Optional<BookData> searchBook = books.stream()
                    .filter(l -> l.title().toUpperCase().contains(search.toUpperCase()))
                    .findFirst(); //Optional para encontrar el primer resultado (si existe)

            if(searchBook.isPresent()){ //Si es verdadero
                System.out.println("Libro Encontrado");
                Book book = new Book(searchBook.get()); // se crea un nuevo libro
                if(!bookRepository.existsByTitle(searchBook.get().title())){ //Si el libro NO existe en la base de datos

                    //Si el autor existe en la base de datos se usa el mismo
                    Author author = authorRepository.findByNameIgnoreCase(searchBook.get().authors().get(0).name())

                            //Si no existe, se crea un nuevo autor y se guarda en la base de datos
                            .orElseGet(() -> authorRepository.save(new Author(searchBook.get().authors().get(0))));

                    //Al libro creado se le agrega el autor
                    book.setAuthor(author);

                    //Y se le agrega el libro a la lista de libros del autor
                    author.getBooks().add(book);

                    //Se guarda el Autor en la base de datos
                    authorRepository.save(author);

                }
                else{ //Si el libro existe en la base de datos
                    System.out.println("No puedes añadir el mismo libro dos veces");
                }

            } else { //Si el libro no se encuentra
                System.out.println("Libro no encontrado");
            }
        }

        public void registeredBooks(){ //Funcion para mostrar todos los libros registrados en la Base de datos
            bookRepository.findAll()
                    .forEach(System.out::println);
        }

        public void searchBookByLanguage(){ //Mostrar libros por su lenguaje
            System.out.println("""
                    Selecciona el lenguage que quieres buscar
                    es - español
                    en - ingles
                    fr - frances
                    pt - portugues
                    
                    -------------------------------------------
                    """);

            var searchLanguage = scanner.nextLine().toLowerCase();
            switch (searchLanguage){
                case("es"):
                    System.out.println("NUMERO DE LIBROS EN ESPANOL :" + bookRepository.countByLanguage(searchLanguage));
                    bookRepository.findByLanguage(searchLanguage).forEach(System.out::println);
                    break;
                case("en"):
                    System.out.println("NUMERO DE LIBROS EN INGLES :" + bookRepository.countByLanguage(searchLanguage));
                    bookRepository.findByLanguage(searchLanguage).forEach(System.out::println);
                    break;
                case("fr"):
                    System.out.println("NUMERO DE LIBROS EN FRANCES :" + bookRepository.countByLanguage(searchLanguage));
                    bookRepository.findByLanguage(searchLanguage).forEach(System.out::println);
                    break;
                case("pt"):
                    System.out.println("NUMERO DE LIBROS EN PORTUGES :" + bookRepository.countByLanguage(searchLanguage));
                    bookRepository.findByLanguage(searchLanguage).forEach(System.out::println);
                    break;
                default:
                    System.out.println("IDIOMA INVALIDO");
                    break;
            }

        }

        public void searchAuthors(){ //Mostrar Autores registrados en la base de datos

            authorRepository.findAll()
                    .forEach(System.out::println);
//            var apiResponse = apiService.connection(url);
//
//            var data = convertData.getData(apiResponse, Books.class);
//
//            List<BookData> books = new ArrayList<>(data.booksData());
//
//            List<Book> listOfBooks = books.stream()
//                    .map(Book::new)
//                    .toList();
//
//            listOfBooks
//                    .forEach(b -> System.out.println(b.getAuthor()));
        }
    }
