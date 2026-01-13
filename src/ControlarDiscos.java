import java.util.Scanner;

public class ControlarDiscos {

    public static Discos[] crearLista(int tamaño) {
        return new Discos[tamaño];
    }

    public static Discos[] listarDisco(Discos[] musica) {
        for (Discos discos : musica) {
            if (discos != null) {
                System.out.println(discos.toString());
            }
        }
        return musica;
    }

    public static Discos[] rellenarDisco(Discos[] musica, String codigo, String nombreAu, String tituloDisc, String gen,
            int duracion) {
        musica[0] = new Discos(codigo, nombreAu, tituloDisc, gen, duracion);
        musica[1] = new Discos(codigo, nombreAu, tituloDisc, gen, duracion);
        return musica;
    }

    public static Discos[] modificarDisco(Discos[] musica, String codigo, String nombreAu, String tituloDisc,
            String gen, int duracion) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Por favor introduzca el codigo del disco que desea cambiar: ");
            codigo = sc.nextLine();
        }
        int indice = -1;
        for (int i = 0; i < musica.length; i++) {
            if (musica[i] != null && musica[i].getCodigo().equalsIgnoreCase(codigo)) {
                indice = i;
                break;
            }
        }
        return musica;
    }

    public static void borrarDisco(Discos[] musica, String codigo) {
        int indice = -1;
        for (int i = 0; i < musica.length; i++) {
            if (musica[i] != null && musica[i].getCodigo().equalsIgnoreCase(codigo)) {
                indice = i;
                i = musica.length;
            }
        }

        if (indice == -1) {
            System.out.println("El disco buscado no existe");
            return;
        }

        musica[indice] = null;
        System.out.println("Disco borrado");
    }
}
