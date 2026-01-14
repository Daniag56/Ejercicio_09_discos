import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            Discos[] musica = ControlarDiscos.crearLista(2);
            int opcion;

            do {
                System.out.println("COLECCION DE DISCOS");
                System.out.println("-------------------");
                System.out.println("-------------------");
                System.out.println("1. Listado");
                System.out.println("2. Nuevo Disco");
                System.out.println("3. Modificar");
                System.out.println("4. Borrar");
                System.out.println("5. Salir");
                System.out.print("Introduzca una opcion: ");
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1:
                        musica = ControlarDiscos.listarDisco(musica);
                        break;
                    case 2:
                        System.out.println("NUEVO DISCO");
                        System.out.println("-------------------");
                        System.out.println("-------------------");
                        System.out.println("Por favor, introduzca los datos del disco, para buscarlo.");
                        System.out.print("1.Codigo: ");
                        sc.nextLine();
                        String codigo = sc.nextLine();
                        System.out.print("2.Autor: ");
                        String autor = sc.nextLine();
                        System.out.print("3.Titulo: ");
                        String titulo = sc.nextLine();
                        System.out.print("4.Genero: ");
                        String genero = sc.nextLine();
                        System.out.print("5.Duracion: ");
                        int duracion = sc.nextInt();

                        ControlarDiscos.rellenarDisco(musica, codigo, autor, titulo, genero, duracion);
                        break;
                    case 3:

                        System.out.println("MODIFICAR");
                        System.out.println("===========");
                        System.out.print("Por favor, introduzca el código del disco cuyos datos desea cambiar: ");
                        sc.nextLine();
                        codigo = sc.nextLine();
                        System.out.println("Introduzca los nuevos datos del disco o INTRO para dejarlos igual.");
                        System.out.print("Codigo: ");
                        String codigoNew = sc.nextLine();
                        System.out.print("Autor: ");
                        autor = sc.nextLine();
                        System.out.print("Titulo: ");
                        titulo = sc.nextLine();
                        System.out.print("Genero: ");
                        genero = sc.nextLine();
                        System.out.print("Duracion: ");
                        duracion = sc.nextInt();
                        ControlarDiscos.modificarDisco(musica, codigo,codigoNew, autor, titulo, genero, duracion);

                        break;
                    case 4:
                        System.out.println("BORRAR");
                        System.out.println("-------------------");
                        System.out.println("-------------------");
                        System.out.println("Introduzca el codigo del disco que desea borrar: ");
                        sc.nextLine();
                        codigo = sc.nextLine();
                        ControlarDiscos.borrarDisco(musica, codigo);
                        break;
                    default:
                        break;
                }
            } while (opcion < 5);

        }

    }
}
