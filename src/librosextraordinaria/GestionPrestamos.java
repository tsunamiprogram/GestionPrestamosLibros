package librosextraordinaria;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

/**
 *
 * @author MSI GAMER2
 */
public class GestionPrestamos {

    Scanner sc = new Scanner(System.in);
    private ArrayList<Prestamo> listaPrestamos;

    public GestionPrestamos() {
        this.listaPrestamos = new ArrayList<>();
    }

    public Connection coneccion() {
        //se crea el objeto para conexion
        Connection conn = null;

        BufferedReader objLectura = null;
        //inicializamos fichero
        FileWriter fichero = null;

        try {
            //creo las variables para los datos de usuario
            String user = "";
            String password = "";
            String url = "";

            // se carga el fichero desde el directorio
            File fich = new File("src/Fichero.txt");
            if (!fich.exists()) {
                throw new FileNotFoundException("Archivo FicheroConeccion.txt no encontrado en src/");
            }
            if (fich.length() == 0) {
                throw new IOException("Error: El archivo esta vacío");
            }

            //se almacena el fichero en el objeto de buffer para lectura
            objLectura = new BufferedReader(new FileReader(fich));
            //creamos la variable para guardar cada linea de el fichero
            String linea = null;
            //relalizamos la lectura de cada linea y la guardamos en las variables

            int cont = 0;

            while ((linea = objLectura.readLine()) != null) {
                if (cont == 0) {
                    user = linea;
                } else if (user == null) {
                    System.out.println("Dato user vacio");
                }
                if (cont == 1) {
                    password = linea;
                } else if (user == null) {
                    System.out.println("Dato password vacio");
                }
                if (cont == 2) {
                    url = linea;
                } else if (user == null) {
                    System.out.println("Dato url vacio");
                }
                cont++;
            }

            if (user != null) {
                System.out.println("Dato user completo");
            }
            if (password != null) {
                System.out.println("Dato password completo");
            }
            if (url != null) {
                System.out.println("Dato url completo");
            }
            Class.forName("com.mysql.cj.jdbc.Driver");
            conn = DriverManager.getConnection(url, user, password);
            System.out.println("");
            System.out.println("---  Conexion Exitosa  ---");
        } catch (Exception e) {
            System.out.println("Exception: " + e.getMessage());
        } finally {
            try {
                if (objLectura != null) {
                    objLectura.close();
                }
            } catch (Exception ex) {
                System.out.println("Error al cerrar el fichero: " + ex.getMessage());
            }
        }

        return conn;
    }

    public void guardarComprastxt(String ficheroPrestamo) {
        BufferedWriter escritor = null;

        try {
            // Usamos StringBuilder para construir el contenido a guardar
            StringBuilder contenido = new StringBuilder();

            // Generamos el contenido línea por línea
            for (Prestamo c : listaPrestamos) {
                String linea = c.getIdPrestamo() + "," + c.getNombreSocio() + "," + c.getFechaPrestamo();
                contenido.append(linea + "\n");
            }

            // Escribimos el contenido al archivo
            escritor = new BufferedWriter(new FileWriter(ficheroPrestamo));
            escritor.write(contenido.toString());

            System.out.println("Exito: se guardo las compras correctamente.");
        } catch (IOException e) {
            System.err.println("Error al guardar el archivo: " + e.getMessage());
        } finally {
            try {
                if (escritor != null) {
                    escritor.close();
                }
            } catch (IOException e) {
                System.err.println("Error al cerrar el archivo: " + e.getMessage());
            }
        }
    }

    public void menu(Prestamo prest, GestionPrestamos gest) throws Exception {
        boolean flag = true;
        while (flag) {
            System.out.println("*****************  MENU PRESTAMOS  *************");
            System.out.println("1. Aniadir Un Libro.");
            System.out.println("2. Eliminar Un Libro.");
            System.out.println("3. Libro Mas Tiempo.");
            System.out.println("4. Libro Menos de X Dias: \n"
                    + "   Devuelve todos los libros prestados por menos dias que el valor indicado");
            System.out.println("5. Crear Prestamo.");
            System.out.println("6. Ver Prestamos Realizados Por Mes y Anio.");
            System.out.println("7. Socio con Mayor Cantidad de Libros Prestados. ");
            System.out.println("8. Ordena Prestamos por Nombre. ");
            System.out.println("0 Salir");

            System.out.print("Teclea la opcion numero: ");
            String opcion = sc.nextLine().trim();
            System.out.println(" ");

            switch (opcion) {
                case "1":
                    System.out.println(" ********* ANIADIR LIBROS ********** ");
                    datosAniadeLibro();
                    break;
                case "2":
                    System.out.println(" ********* ELIMINAR LIBRO ********** ");
                    prest.eliminaLibro();
                    break;
                case "3":
                    System.out.println(" ********* LIBRO MAS TIEMPO ********** ");
                    System.out.print(prest.libroMasTiempo());
                    System.out.println("\n");
                    break;
                case "4":
                    System.out.println(" ********* LIBRO MENOS DE X DIAS ********** ");
                    prest.librosMenosDeXDias();
                    break;
                case "5":
                    System.out.println(" ********* CREAR PRESTAMO ********** ");
                    creaPrestamo();
                    break;
                case "6":
                    System.out.println(" ********* VER PRESTAMOS POR MES Y ANIO ********** ");
                    System.out.println(" Ingresa el Anio que Quieres Buscar entre 2025 y 2027");
                    String anioin = sc.nextLine();
                    System.out.println(" Ingresa el Mes que Quieres Buscar");
                    String mesin = sc.nextLine();
                    /**
                     * no es necesaria la creacion de la instancia con New se
                     * puede utilizar directamente. GestionPrestamos
                     * listaPrestXMes = new GestionPrestamos();*
                     */

                    GestionPrestamos listaPrestXMes = getPrestamosPorMes(anioin, mesin, gest);
                    for (Prestamo list : listaPrestXMes.getListaPrestamos()) {
                        System.out.println(list);
                        int cont = 1;
                        for (String listLib : list.getLibros()) {
                            System.out.println("  Libro " + cont + ": " + listLib);
                            cont++;
                        }
                        System.out.println("\n");
                    }
                    break;
                case "7":
                    System.out.println(" ********* VER SOCIO MAS ACTIVO ********** ");
                    System.out.println("Socio Con Mas Libros: " + getSocioMasActivo(gest) + "\n");
                    break;
                case "8":
                    System.out.println(" ********* ORDENAR PRESTAMOS POR NOMBRE ********** ");
                    ordenaPrestamos(gest);
                    break;
                case "9":

                    break;
                case "10":

                    break;
                case "0":
                    System.out.println("Saliendo...");
                    flag = false;
                    break;
                default:
                    System.out.println("Opcion no valida...");
                    ;
            }
        }
    }

    public void nuevoSocio() throws Exception {
        Prestamo nuevoPrest2 = new Prestamo();
        System.out.println(" -------------  Crear Nuevo Socio  -------------- ");
        System.out.println("  Ingresa Nombre ");
        String nombreS = sc.nextLine();
        nuevoPrest2.setNombreSocio(nombreS);
        System.out.println("  Ingresa Direccion del  Asociado ");
        String direccion = sc.nextLine();
        nuevoPrest2.setDireccionSocio(direccion);
        System.out.println("  Ahora Ingresa la Fecha ");
        System.out.println("  Ingresa Dia ");
        String dia = sc.nextLine();
        System.out.println("  Ingresa Mes ");
        String mes = sc.nextLine();
        System.out.println("  Ingresa anio ");
        String anio = sc.nextLine();

        if (verificaDatoNumero(dia) && verificaDatoNumero(mes) && verificaDatoNumero(anio)) {
            int diaInt = Integer.parseInt(dia);
            int mesInt = Integer.parseInt(mes);
            int anioInt = Integer.parseInt(anio);
            //si los datos son los correctos los aniadimos a la variable 
            if (esFechaValida(diaInt, mesInt, anioInt)) {
                String fechaP = String.format("%02d-%02d-%04d", diaInt, mesInt, anioInt);
                System.out.println("Datos Correctos");
                nuevoPrest2.setFechaPrestamo(fechaP);
                String lib = "";
                System.out.println("  Ingresa Nombre del Libro");
                lib = sc.nextLine();
                String diaLib = "";
                System.out.println("  Ingresa Dias Prestamo");
                diaInt = 0;
                diaLib = sc.nextLine().trim();
                if (verificaDatoNumero(diaLib)) {
                    diaInt = Integer.parseInt(diaLib);
                    nuevoPrest2.anyadeLibro(lib, diaInt);
                }
                listaPrestamos.add(nuevoPrest2);
                System.out.println("Primer Prestamo Agregado Exitosamente \n");

            } else {
                System.out.println("Fecha No es Valida \n");
            }
        }
    }

    public void socioAntiguo() throws Exception {
        System.out.println("************** Lista de socios *************");

        for (Prestamo com : listaPrestamos) {

            System.out.println("ID: " + com.getIdPrestamo() + " Nombre Socio: " + com.getNombreSocio());
        }
        System.out.println("Escriba Nombre de Socio");
        String nombreS = "";
        String direcc = "";
        String fechaAnt = "";

        boolean flag = false;
        nombreS = sc.nextLine().trim();

        for (Prestamo com : listaPrestamos) {
            if (com.getNombreSocio().equalsIgnoreCase(nombreS)) {
                flag = true;
                direcc = com.getDireccionSocio();
                fechaAnt = com.getFechaPrestamo();
                System.out.println("ID: " + com.getIdPrestamo() + "Socio: " + nombreS);
                if (flag) {
                    System.out.println("  Ahora Ingresa la Fecha de Prestamo");
                    System.out.println("  Ingresa Dia");
                    String dia = sc.nextLine();
                    System.out.println("  Ingresa Mes");
                    String mes = sc.nextLine();
                    System.out.println("  Ingresa anio");
                    String anio = sc.nextLine();

                    if (verificaDatoNumero(dia) && verificaDatoNumero(mes) && verificaDatoNumero(anio)) {
                        int diaInt = Integer.parseInt(dia);
                        int mesInt = Integer.parseInt(mes);
                        int anioInt = Integer.parseInt(anio);
                        //si los datos son los correctos los aniadimos a la variable 
                        if (esFechaValida(diaInt, mesInt, anioInt)) {
                            String fechaP = dia + "-" + mes + "-" + anio;
                            System.out.println("Datos Correctos");
                            do {
                                if (!fechaP.contentEquals(fechaAnt)) {
                                    com.setFechaPrestamo(fechaP);
                                    String lib = "";
                                    System.out.println("  Ingresa Nombre del Libro");
                                    lib = sc.nextLine();
                                    String diaLib = "";
                                    System.out.println("  Ingresa Dias Prestamo");
                                    diaInt = 0;
                                    diaLib = sc.nextLine().trim();
                                    if (verificaDatoNumero(diaLib)) {
                                        diaInt = Integer.parseInt(diaLib);
                                        com.anyadeLibro(lib, diaInt);
                                    }
                                    System.out.println("Prestamo Agregado Correctamente \n");
                                } else {
                                    System.out.println("Fecha Debe ser Diferente Dia");
                                }
                            } while (fechaP.contentEquals(fechaAnt));

                        }
                    }

                }
            }
        }
        if (!flag) {
            System.out.println("Nombre de socio no encontrado. Verifica el nombre.\n");
            return;//con eset return hacemos que salga del metodo si no lo encontro
        }

    }

    private void datosAniadeLibro() throws Exception {
        System.out.println(" ********* ANIADIR LIBRO ********** ");
        if (!listaPrestamos.isEmpty()) {
            System.out.println("1. Crear un Nuevo Socio y Prestamo.\n"
                    + "2. Aniadir Prestamo a uno ya Creado.");
            System.out.print("Teclea Numero de la opcion:\n ");
            int opcion = 0;
            try {
                opcion = sc.nextInt();
                System.out.println(" ");
                sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: " + e);
            }
            switch (opcion) {
                case 1:
                    nuevoSocio();
                    break;
                case 2:
                    socioAntiguo();
                    break;
                default:
                    System.out.println("No ha Tecleado Opcion Correcta");
            }
        } else {
            System.out.println("La lista de Socios esta Vacia.");
            nuevoSocio();
        }
    }

    private boolean esFechaValida(int dia, int mes, int anio) {
        //validar los rangos.
        if (mes < 1 || mes > 12) {
            System.out.println("Error: Mes debe estar entre 1 y 12.");
            return false;
        }
        if (dia < 1 || dia > 31) {
            System.out.println("Error: Dia debe estar entre 1 y 31.");
            return false;
        }
        if (anio < 2025 || anio > 2027) {
            System.out.println("Error anio debe ser dentro de este anio");
            return false;
        }
        return true;
    }

    public boolean verificaDatoNumero(String dato) {
        //Verificamos si es numero Valido
        try {
            int numero = Integer.parseInt(dato);
            //Numero debe ser entero positivo
            if (numero < 0) {
                System.out.println("El numero debe ser positivo.\n");
                return false;
            }
            return true;
        } catch (NumberFormatException e) {
            System.out.println("Error: Ingresa solo digitos (0-9). \n");
            return false;
        }
    }

    private GestionPrestamos getPrestamosPorMes(String anioin, String mesin, GestionPrestamos prest) {
        int mesBuscado = 0;
        int anioBuscado = 0;
        /**
         * if (fech[1].equals(String.valueOf(mes)) &&
         * fech[2].equals(String.valueOf(anio))) {
         * listaPrestXMes.listaPrestamos.add(list); }
         */
        GestionPrestamos reGestion = new GestionPrestamos();
        if (prest.listaPrestamos.isEmpty()) {
            System.out.println("La Lista esta Vacia ");
            System.out.println("Debes Crear Primero Una lista. \n");
            return reGestion;
        } else {
            try {
                int cont = 0;
                if (verificaDatoNumero(mesin) && verificaDatoNumero(anioin)) {
                    mesBuscado = Integer.parseInt(mesin);
                    anioBuscado = Integer.parseInt(anioin);
                    System.out.println("Prestamos en: Mes " + String.format("%02d", mesBuscado) + "/Anio " + anioBuscado);
                    boolean flag = false;
                    for (Prestamo list : prest.listaPrestamos) {
                        String fech[] = list.getFechaPrestamo().split("-");
                        int mesPrest = Integer.parseInt(fech[1]);
                        int anioPrest = Integer.parseInt(fech[2]);
                        cont++;
                        if (mesPrest == mesBuscado && anioPrest == anioBuscado) {
                            reGestion.registrarPrestamo(list);
                            flag = true;
                        }
                    }
                    if (!flag) {
                        System.out.println("No hay Prestamos en este Anio o Mes: " + String.format("%02d", mesBuscado) + "/Anio " + anioBuscado);
                    }
                    System.out.println("\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error de Numero: " + e.getMessage());
            }
        }

        return reGestion;
    }

    public void creaPrestamo() throws Exception {
        //verificamos si el prestamo No existe
        String nombreSoc = "";
        String dirSoc = "";
        if (listaPrestamos.isEmpty()) {
            nuevoSocio();
        } else {
            //verificamos si el prestamo ya existe
            System.out.println("1. Crear un Nuevo Socio y Prestamo.\n"
                    + "2. Aniadir Prestamo a uno ya Creado.");
            System.out.print("Teclea Numero de la opcion:\n ");
            int opcion = 0;
            try {
                opcion = sc.nextInt();
                System.out.println(" ");
                sc.nextLine();
            } catch (Exception e) {

            }
            switch (opcion) {
                case 1:
                    nuevoSocio();
                    break;
                case 2:
                    socioAntiguo();
                    break;
                default:
                    System.out.println("No ha Tecleado Opcion Correcta");
            }

        }
    }

    public String getSocioMasActivo(GestionPrestamos prest) {
        //asignamos variables para usar y comparar numero mayor 
        int masLib = 0;
        String nombre = "";
        int cont = 0;
        int socio = 0;
        boolean flag = false;
        try {
            if (prest.listaPrestamos.isEmpty()) {
                System.out.println("No Existe Pretamos \n");
            } else {
                //iteramos dentro de libros y obtenemos dias de prestados si es mayor a el anterior lo va sumando y al final quedaria el de numero mayor.
                //asumimos que tenemos por lo menos un libro
                for (Prestamo list : prest.listaPrestamos) {
                    for (String listLib : list.getLibros()) {
                        cont++;
                    }
                    socio++;
                    System.out.println("socio:" + socio + " Libros " + cont);
                    if (cont > masLib) {
                        masLib = cont;
                        nombre = list.getNombreSocio();
                    }
                    cont = 0;
                    System.out.println("");
                }
                cont = 1;
            }
        } catch (Exception e) {
            System.out.println("Exception: " + e);
        }
        return nombre;

    }

    public void ordenaPrestamos(GestionPrestamos prest) {
        /**
         * ordenar listaPrestamos por nombre del socio
         */
        int cont= 97;
        int cont2= 1;
        char letra = ' ';
        boolean flag = false;
        //boolean flag2 = false;
        LinkedList<String> listOrdenada = new LinkedList<>();
        
        for (Prestamo list : prest.listaPrestamos) {
            String nombre = list.getNombreSocio().trim().toLowerCase();
            
            letra = nombre.charAt(0);
            if (flag == false) {
                listOrdenada.add(nombre);
                cont = (int) letra;
                flag = true;
            }else{
                int num = letra;
                if(letra == 97 ) {
                listOrdenada.addFirst(nombre);
                }else if (listOrdenada.size() == 1 && letra < cont ) {
                listOrdenada.add(0, nombre);
                cont = letra;
                cont2++;
                }else if(listOrdenada.size() == cont2 && letra < cont ) {
                listOrdenada.add(0, nombre);
                cont = letra;
                cont2++;
                }else if(listOrdenada.size() > 2 && letra < cont ) {
                listOrdenada.add(1, nombre);
                cont = letra;
                }else{
                    listOrdenada.add(nombre);
                    cont = letra;
                }
            }
        }
        for (String list : listOrdenada ) {
            System.out.println("nombre " + list);
        }
        System.out.println("");
    }

    public void guardarPrestamostxt() {
        /**
         * Guardar los préstamos uno a uno en un fichero de texto llamado
         * “prestamos.txt”
         */
    }

    public void insertaPrestamos() {
        /**
         * insertar en una tabla PRESTAMOS de una BBDD los datos del fichero de
         * texto Los campos de la tabla son el código depréstamo, nombre del
         * socio y f echa del préstamo. La información proviene del fichero
         * “prestamos.txt”.
         */
    }

    public ArrayList<Prestamo> getListaPrestamos() {
        return listaPrestamos;
    }

    public void registrarPrestamo(Prestamo prestamo) {
        prestamo.asignarId();
        this.listaPrestamos.add(prestamo);
    }

    public void setListaPrestamos(ArrayList<Prestamo> listaPrestamos) {
        this.listaPrestamos = listaPrestamos;
    }

    @Override
    public String toString() {
        return "GestionPrestamos: " + "listaPrestamos=" + listaPrestamos + '.';
    }

}
