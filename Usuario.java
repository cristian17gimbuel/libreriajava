public class Usuario {
    /* atributos */
    String nombreUsuario;
    Long idUsuario;
    Integer contadorLibros;
    Libro[] librosPrestados;



    /* constructor */
    Usuario (String nombreUsuario, Long idUsuario, Integer contadorLibros){
        if (nombreUsuario != null){
            this.nombreUsuario=nombreUsuario;
        }else{
            this.nombreUsuario = "";
        }
        if (idUsuario != null) {
            this.idUsuario=idUsuario;
        }else{
            this.idUsuario = 0L; 
        }

        
        // contador en 0
        if (contadorLibros != null) {
            this.contadorLibros=contadorLibros;
        }else{
            this.contadorLibros = 0;
        }
        this.librosPrestados = new Libro[3];
    }

    /* metodo */


    void mostrar(){
        System.out.println("El nombre del ususario es : " + nombreUsuario);
        System.out.println("El id del usuario es : " + idUsuario);
        System.out.println("Los libros prestados son : ");
        if (contadorLibros ==0) {
            System.out.println("No tienes libros prestados.");
        } else {
            for (int i = 0; i < contadorLibros; i++ ){
                /* Ayuda */
                if (librosPrestados[i] != null) {
                    librosPrestados[i].mostrar_datos();
                }
            }
        }
    }


    void prestar(Libro libro){
        if (contadorLibros < librosPrestados.length) {
            /* IA */
            librosPrestados[contadorLibros] = libro; 
            contadorLibros++;
            System.out.println("Prestamo exitoso, recuerda que el limite de prestamo es de " + librosPrestados.length + " libros.");
        }else{
            System.out.println("No es posible el prestamo, ya que superaste el limite.");
        }
    }

    Boolean canti = false;

    void devolver(Libro libro){
        for (int i = 0; i < contadorLibros; i++){
            if (librosPrestados[i] == libro){
                librosPrestados[i] = librosPrestados[contadorLibros-1];
                librosPrestados[contadorLibros-1] = null;
                contadorLibros--;
                System.out.println("El libro entregado exitosamente.");
                canti = true;
                return;
            }
        }
        System.out.println("Querid@ " + nombreUsuario + " usted aun no tiene libros prestados.");
    }
}
