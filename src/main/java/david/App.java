package david;

/**
 * Hello world!
 */
public class App {
  public static void main(String[] args) {
    System.out.println("esta andando... ");
    EmpleadoTiempoCompleto e1 = new EmpleadoTiempoCompleto("jose larrastra", 1235.00);
    EmpleadoPorHora e2 = new EmpleadoPorHora("lolo camote", 0.0, 12, 22000.00);
    System.out.println(e1.CalculaSalario());
    System.out.println(e2.CalculaSalario());
    Autor a1 = new Autor("lolo", "camote", "gcreti.com", 'M');
    Libro l1 = new Libro("los juegos de la ambruna", 500.00, 14, a1);
    System.out.println(a1.toString());
    System.out.println(l1.toString());
    System.out.println(l1.getAutor());
    Cliente c1 = new Cliente("chico locoto", 0.15);
    System.out.println(c1.toString());
    Factura f1 = new Factura(c1);
    System.out.println(f1.toString());
    System.out.println(f1.Descuento(25000.00));
  }
}
