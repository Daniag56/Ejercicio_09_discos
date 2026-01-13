public class Discos {
    public String codigo;
    public String nombreAutor;
    public String tituloDisco;
    public String genero;
    public int duracion;

    public Discos(String codigo, String nombreAutor, String tituloDisco, String genero, int duracion) {
        this.codigo = codigo;
        this.nombreAutor = nombreAutor;
        this.tituloDisco = tituloDisco;
        this.genero = genero;
        this.duracion = duracion;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreAutor() {
        return nombreAutor;
    }

    public void setNombreAutor(String nombreAutor) {
        this.nombreAutor = nombreAutor;
    }

    public String getTituloDisco() {
        return tituloDisco;
    }

    public void setTituloDisco(String tituloDisco) {
        this.tituloDisco = tituloDisco;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    @Override
    public String toString() {
        return "LISTADO "     +    
               "\n codigo=" + codigo + 
               "\n nombreAutor=" + nombreAutor + 
               "\n tituloDisco=" + tituloDisco + 
               "\n genero=" + genero + 
               "\n duracion=" + duracion;
    }
    
}
