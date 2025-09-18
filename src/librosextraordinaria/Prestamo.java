package librosextraordinaria;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

/**
 *
 * @author MSI GAMER2
 */
public class Prestamo {

    Scanner sc = new Scanner(System.in);

    private static int cont = 1001;
    private int idPrestamo;
    private String nombreSocio;
    private String direccionSocio;
    private String fechaPrestamo;
    private ArrayList<String> libros = new ArrayList<>();// aqui asignaremos los libros prestados
    private ArrayList<Integer> diasPrestamo = new ArrayList<>();//aqui asignaremos los dias de prestamo

    //insertamos constructor vacio para evitar problemas en futuros errores.
    public Prestamo() {
    }
    //para hacer coincidir en ambas colecciones lo parametrisamos en ambos constructores a la vez y los usaremos a la vez.    
    //codificamos el constructor con todas las propiedades Excepto idPrestamo

    /**
     *
     * @param nombreSocio
     * @param direccionSocio
     * @param fechaPrestamo
     * @param libros
     * @param diasPrestamo
     * @throws Exception
     */
    public Prestamo(String nombreSocio, String direccionSocio, String fechaPrestamo, ArrayList<String> libros, ArrayList<Integer> diasPrestamo) throws Exception {
        //id se inicializa automaticamente autoincrementable
        this.idPrestamo = cont++;
        setNombreSocio(nombreSocio);
        this.direccionSocio = direccionSocio;
        this.fechaPrestamo = fechaPrestamo;
        this.libros = new ArrayList<>(libros);
        this.diasPrestamo = new ArrayList<>(diasPrestamo);
        cont++;
    }

    //codificamos el constructor con todas las propiedades pasadas como parametro excepto libros y diasPrestamo
    public Prestamo(String nombreSocio, String direccionSocio, String fechaPrestamo) throws Exception {
        idPrestamo = cont++;
        setNombreSocio(nombreSocio);
        //se inicializan vacias
        this.direccionSocio = direccionSocio;
        this.fechaPrestamo = fechaPrestamo;
    }
    
    public void asignarId() {
        this.idPrestamo = cont++;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public String getNombreSocio() {
        return nombreSocio;
    }

    public String getDireccionSocio() {
        return direccionSocio;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public ArrayList<String> getLibros() {
        return libros;
    }

    public ArrayList<Integer> getDiasPrestamo() {
        return diasPrestamo;
    }

    //codificamos para mostrar libross menores a X dias.
    public void librosMenosDeXDias() {
        //declaramos las variables
        int a;
        int menor = 0;
        String in = "";
        int dias = 0;
        try {
            System.out.println("Ingresa El numero de Dias ");
            in = sc.nextLine().trim();
            dias = Integer.parseInt(in);
        } catch (Exception e) {
            System.out.println("Error Vuelve a Intentarlo Dias Numeros" + e.getMessage());
        }
        //verificamos que no este vacio
        if (diasPrestamo.isEmpty()) {
            System.out.println("No Existen Prestamos \n");
        } else {
            //iteramos dentro diasPrestamos
            if (dias > 0) {
                for (int i = diasPrestamo.size() - 1; i >= 0; i--) {
                    //obtenemos los dias de ese diasPrestamos
                    a = diasPrestamo.get(i);
                    //verificamos que todos los diasPrestamos que sean menores que el indicado los mostramos.
                    if (a < dias) {
                        System.out.println(" Prestamos Menores que " + dias + ": " + libros.get(i) + ", " + a + " dias");
                    }
                }
                System.out.println("\n");
            } else {
                System.out.println("Debe ser Numero Mayor a 0");
            }
        }
    }

    //codificamos para mostrar libroPrestamo con mas tiempo
    public String libroMasTiempo() {
        //asignamos variables para usar y comparar numero mayor 
        int a;
        int masTiempo = 0;
        String nombre = "";
        try {
            if (diasPrestamo.isEmpty()) {
                System.out.println("No Existe Pretamos \n");
            } else {
                //iteramos dentro de libros y obtenemos dias de prestados si es mayor a el anterior lo va sumando y al final quedaria el de numero mayor.
                //asumimos que tenemos por lo menos un libro
                for (int i = diasPrestamo.size() -1; i >= 0; i--) {
                    a = diasPrestamo.get(i);
                    if (a > masTiempo) {
                        masTiempo = a;
                        nombre = libros.get(i);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }
        nombre += ", dias " + masTiempo;
        return nombre;
    }

    //codificamos para eliminar libros
    public void eliminaLibro() {
        //Inicializamos variable para borrar
        String libBorrar = "";

        try {
            int indice = 1;
            //Verificamos si la collection libroPrestamo no esta vacia. 
            if (libros.isEmpty()) {
                System.out.println("No tiene Libros");
            } else {
                //iteramos en la collection
                for (int i = 0; i < libros.size(); i++) {
                    System.out.println("Id Libro: " + indice + ", Libro: " + this.libros.get(i) + ", Dias Prestamo: " + this.diasPrestamo.get(i));
                    indice++;
                }
                System.out.println("Escribe Numero del Libro quieres Eliminar o 0 para cancelar");
                //obtenemos el libroPrestamo
                libBorrar = sc.nextLine().trim();
                //comprobamos que sea diferente de null    
                boolean flag = true;
                if (libBorrar != null && flag == true) {
                    if (libBorrar.equals("0")) {
                        System.out.println("Saliendo... \n");
                        flag = false;
                    } else {
                        int lib = 0;
                        try {
                            lib = Integer.parseInt(libBorrar);
                            //si es diferente de null iteramos en sentido contrario para evitar que si esta en medio el prestamo tengamos que devolver la iteriacion que si fuera en orden ascendente.
                            //si el libro Prestamo esta lo eliminamos de la collection.
                            lib -= 1;
                            if (lib >= 0 && lib < libros.size()) {
                                this.libros.remove(lib);
                                this.diasPrestamo.remove(lib);
                                System.out.println("Libro Eliminado Correctamente \n");
                                flag = false;
                            } else {
                                System.out.println("Numero Fuera de Rango Lista.");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Solo Numeros, Error: " + e);
                        }
                    }

                }
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }
    }

    //codificamos para aniadir libroPrestamo
    public void anyadeLibro(String lib, int dia) {
        if (!lib.isEmpty() && dia > 0) {
            //como es un arrayList el libro se asigna automaticamente al final de la collection.
            this.libros.add(lib);
            //almacenamos el numero de dias al mismo tiempo y al final de la collection.
            this.diasPrestamo.add(dia);
            //mostramos el indice de el prestamo y miramos dentro del array asegurando que si esta dentro.
            System.out.println("Prestamo Numero: " + this.libros.size() + ", Nombre Libro: " + lib + ", Dias Prestamo: " + dia);

            //como son ArrayList permite repetidos.
            System.out.println(" ");
        } else {
            System.out.println("Error: No puede haber Campos Vacios, Numero debe ser mayor a 0");
        }
    }

    public void setNombreSocio(String nombreSocio) throws Exception {
        if (nombreSocio.isEmpty()) {
            throw new Exception("Nombre no puede estar Vacio");
        } else {
            this.nombreSocio = nombreSocio;
        }
    }

    public void setDireccionSocio(String direccionSoc) throws Exception {
        if (direccionSoc.isEmpty()) {
            throw new Exception("No puede estar Vacio");
        } else {
            this.direccionSocio = direccionSoc;
        }        
    }

    public void setFechaPrestamo(String fechaPrest)throws Exception {
        if (fechaPrest.isEmpty()) {
            throw new Exception("No puede estar Vacio");
        } else {
            this.fechaPrestamo = fechaPrest;
        }
    }

    public void setLibros(ArrayList<String> libros) {
        this.libros = libros;
    }

    public void setDiasPrestamo(ArrayList<Integer> diasPrestamo) {
        this.diasPrestamo = diasPrestamo;
    }

    @Override
    public String toString() {
        return "Prestamo: \n"
                + "idPrestamo: " + idPrestamo
                + "\n Nombre Socio: " + nombreSocio
                + "\n direccionSocio=" + direccionSocio
                + "\n fechaPrestamo=" + fechaPrestamo + '.';
    }

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 79 * hash + Objects.hashCode(this.nombreSocio);
        hash = 79 * hash + Objects.hashCode(this.fechaPrestamo);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Prestamo other = (Prestamo) obj;
        if (!Objects.equals(this.nombreSocio, other.nombreSocio)) {
            return false;
        }
        return Objects.equals(this.fechaPrestamo, other.fechaPrestamo);
    }

}
