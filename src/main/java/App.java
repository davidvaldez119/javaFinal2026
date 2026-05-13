package guia4;

import java.time.LocalDate;

/**
 * Hello world!
 */
public class App {
  public static void main(String[] args) {
    System.out.println("esta andando !!!");
    LocalDate hoy = LocalDate.now();
    /*
     * try {
     * Libro l1 = new Libro("comanche", "von_Patoven", 25.30, hoy);
     * 
     * System.out.println("se creo un libro con exito ");
     * System.out.println(l1.getFecha());
     * } catch (Exception e) {
     * e.getStackTrace();
     * }
     */

    Libro l1 = new Libro("comanche", "von_Patoven", 25.30, hoy);

    System.out.println(l1.getFecha());


  }
}
