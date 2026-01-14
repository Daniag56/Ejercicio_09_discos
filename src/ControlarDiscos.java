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
        for (int i = 0; i < musica.length; i++) {
            if (musica[i] == null) {
                musica[i] = new Discos(codigo, nombreAu, tituloDisc, gen, duracion);
                System.out.println("Disco añadido correctamente");
                return musica;
            }
        }

        return musica;
    }

    public static Discos[] modificarDisco(Discos[] musica, String codigoOrigin,String codigoNew, String nombreAu, String tituloDisc,
            String gen, int duracion) {

        int indice = -1;
        for (int i = 0; i < musica.length; i++) {
            if (musica[i] != null && musica[i].getCodigo().equalsIgnoreCase(codigoOrigin)) {
                indice = i;
                break;
            }
        }
        if (indice == -1) {
            System.out.println("El disco buscado no existe");
            return musica;
        }
        musica[indice].setCodigo(codigoNew);
        musica[indice].setNombreAutor(nombreAu);
        musica[indice].setTituloDisco(tituloDisc);
        musica[indice].setGenero(gen);
        musica[indice].setDuracion(duracion);
        System.out.println("Disco modificado correctamente");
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