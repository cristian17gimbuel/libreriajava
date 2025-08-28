public class Libro { 
    /* Atributos */
    String nombre_libro;
    String autor;
    String titulo;
    Long codigo = 0L;
    Integer cantidad = 0;


    /* constructor */
    public Libro(String titulo, String autor, String nombre_libro){
        this.titulo = titulo;
        this.autor = autor;
        this.nombre_libro = nombre_libro;
    }


    /* gets */
    public String getnombre_libro(){
        return nombre_libro;
    }


    /* metodo */
    void mostrar_datos(){
        System.out.println("El nombre del libro es : " + nombre_libro);
        System.out.println("El titulo es : " + titulo);
        System.out.println("El autor es : " + autor);
        System.out.println("El codigo es : " + codigo);
        System.out.println("Disponibles : " + cantidad + " libros.");
    }


    void marcar_disponible(Boolean disponible){
        if (cantidad != null && cantidad > 0){
            System.out.println("Afortunado, aun hay " + cantidad +" libros disponibles :).");
        }else{
            System.out.println("Ahssss socio, ya no hay libros para prestar :(. )");
        }
    }
}
