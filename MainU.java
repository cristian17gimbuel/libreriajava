import java.util.Scanner;
public class MainU {
    public static void main(String[] args){
        Scanner classgim = new Scanner(System.in);

        /* crear milibro y miusuario */
        Usuario mUsuario = new Usuario("Cristian", 0L, 0);
        Libro mLibro = new Libro("ALKOSTO", "Jose Gimbuel", "Yo antes de ti");

        /* pedir datos libro */
        System.out.println("INFORMACION DE LOS LIBROS");
        System.out.println("Por favor ingresa el nombre del libro : ");
        mLibro.nombre_libro = classgim.nextLine();
        System.out.println("Por favor ingresa el autor del libro : ");
        mLibro.autor = classgim.nextLine();

        System.out.println("Por favor ingresa el codigo del libro : ");
        /* ayuda de IA */
        while (!classgim.hasNextLong()){
            System.out.println("Por favor ingresa un número válido para el código:");
            classgim.next();
        }
        mLibro.codigo = classgim.nextLong();

        System.out.println("Por favor ingresa el stock del libro : ");
        /* ayuda de IA */
        while (!classgim.hasNextInt()){
            System.out.println("Por favor ingresa un número válido para el stock:");
            classgim.next();
        }
        mLibro.cantidad = classgim.nextInt();
        classgim.nextLine();

        /* pedir datos de usuario */
        System.out.println("INFORMACION DEL USUARIO");
        System.out.println("Por favor ingrese su nombre : ");
        mUsuario.nombreUsuario = classgim.nextLine();

        System.out.println("Por favor ingrese su id :");
        /* ayuda de IA */
        while (!classgim.hasNextLong()){
            System.out.println("Por favor ingresa un id válido:");
            classgim.next();
        }
        mUsuario.idUsuario = classgim.nextLong();
        classgim.nextLine();

        /* pedir libro */
        int opcion;
        do{
            System.out.println("----MENÚ LIBRO-----");
            System.out.println("1. Mostrar información del libro.");
            System.out.println("2. Libros disponibles");
            System.out.println("3. Salir del sistema.");
            System.out.println("Por favor ingresa la opcion deseada :");
            /* ayuda de IA */
            while (!classgim.hasNextInt()){
                System.out.println("Ingresa una opción válida (1-3):");
                classgim.next();
            }


            opcion = classgim.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Esta es la información de libros.");
                    mLibro.mostrar_datos();
                    break;
                case 2:
                    System.out.println("Los libros disponibles son : ");
                    mLibro.marcar_disponible(true);
                    break;
                case 3:
                    System.out.println("Saliendo del sistema....");
                    break;
                default:
                    System.out.println("La opcion ingresada no es CORRECTA.");
                    break;
            }

            if (opcion != 3) {
                int opcion1;
                do{
                    System.out.println("-----MENÚ USUARIO-----");
                    System.out.println("1. Mostrar información del usuario.");
                    System.out.println("2. Solicitar prestamo de libro.");
                    System.out.println("3. Devolucion de libro.");
                    System.out.println("4. Salir del sistema.");
                    System.out.println("Por favor ingresa la opcion deseada :");
                    /* ayuda de IA */
                    while (!classgim.hasNextInt()){
                        System.out.println("Ingresa una opción válida (1-4):");
                        classgim.next();
                    }


                    opcion1 = classgim.nextInt();
                    switch (opcion1) {
                        case 1:
                            System.out.println("Esta es la informacion registrada del usuario. ");
                            mUsuario.mostrar();
                            break;
                        case 2:
                            System.out.println("Solicitando prestamo de libro...");
                            mUsuario.prestar(mLibro);
                            break;
                        case 3:
                            System.out.println("Devolviendo libro...");
                            mUsuario.devolver(mLibro);
                            break;
                        case 4:
                            System.out.println("Saliendo del menu usuario...");
                            break;
                        default:
                            System.out.println("La opcion ingresada es INCORRECTA.");
                            break;
                    }
                }while(opcion1 != 4);
            }
        }while(opcion !=3);
        classgim.close();
    }
    /* Me ayude de la IA pero entendi, casi todo el ejercicio lo hizo yo. */
}
