package librosextraordinaria;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/**
 *
 * @author MSI GAMER2
 */
public class PrincipalLibrosExtraordinaria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) throws Exception {
        // TODO code application logic here
        GestionPrestamos gestion = new GestionPrestamos();
        
        Prestamo pres = new Prestamo();
        pres.setNombreSocio("pedro");
        pres.setDireccionSocio("calle");
        pres.setFechaPrestamo("02-02-2025");
        
        /** Forma 1 de agregar el ArrayList libros*/
        ArrayList<String> libList = new ArrayList<>(Arrays.asList(
                "Cuentos Peregrinos", "El monje Que vendio Su Ferrari"
        ));
        pres.setLibros(libList);
        /** Forma 2 de agregar el ArrayList dias Libros*/
        ArrayList<Integer> diasList = new ArrayList<>();
        diasList.add(20);
        diasList.add(30);        
        pres.setDiasPrestamo(diasList);
        /**Guardar en GestionPrestamo */
        gestion.registrarPrestamo(pres);
        
        /***************** Objeto 2 *****************************/
        Prestamo pres2 = new Prestamo();
        pres2.setNombreSocio("Juana");
        pres2.setDireccionSocio("carrera");
        pres2.setFechaPrestamo("03-02-2025");
        /** Forma 1 de agregar el ArrayList libros*/
        ArrayList<String> libList2 = new ArrayList<>();
        libList2.add("Aprendiendo de los mejores"); 
        libList2.add("El Metodo Silva");
        //libList2.add("El Poder de los 5 Segundos");
        pres2.setLibros(libList2);
        
        ArrayList<Integer> diasList2 = new ArrayList<>();
        diasList2.add(25);
        diasList2.add(15);        
        pres2.setDiasPrestamo(diasList2);
        gestion.registrarPrestamo(pres2);
        
        /***************** Objeto 3 *****************************/
        Prestamo pres3 = new Prestamo();
        pres3.setNombreSocio("estif");
        pres3.setDireccionSocio("carrera tal, calle tal, piso tal");
        pres3.setFechaPrestamo("04-02-2025");
        /** Forma 1 de agregar el ArrayList libros*/
        ArrayList<String> libList3 = new ArrayList<>();
        libList3.add("Javascript Inspirate"); 
        libList3.add("Introduction Css");
        libList3.add("Eloquent JavaScript");
        pres3.setLibros(libList3);
        /** Forma 2 de agregar el ArrayList dias Libros*/
        ArrayList<Integer> diasList3 = new ArrayList<>();
        diasList3.add(25);
        diasList3.add(15);        
        pres3.setDiasPrestamo(diasList3);
        gestion.registrarPrestamo(pres3);

        gestion.menu(pres, gestion);
    }
}
