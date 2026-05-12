package guia4;

import java.util.List;

public class Tienda {

  private List<Libro> array;

  public Tienda(List<Libro> array) {
    this.array = array;
  }

  public List<Libro> getArray() {
    return array;
  }

  public void setArray(List<Libro> array) {
    this.array = array;
  }

  public void agregar(Libro lib) {
    this.array.add(lib);

  }

  public void eliminar(Libro lib) {
    if (!array.isEmpty()) {
      this.array.remove(lib);
    }
    System.out.println("el arreglo esta vacio");
  }

  public void muestra(List<Libro> array) {
    for (Libro libro : array) {
      // System.out.println(libro.toString());es lo mismo que lo de abajo
      System.out.println(libro);
    }
  }

  public Libro buscaLibro(List<Libro> array, String tituloBuscado) {

    if (array.isEmpty()) {
      System.out.println("arreglo vacio");
    } else {
      for (Libro libro : array) {
        if (libro.getTitulo().equals(tituloBuscado)) {
          return libro;
        }
      }
    }
    return null;
  }

  public void actualisaPrecio(List<Libro> array, Double precioNuevo, String titulo) {
    if (array.isEmpty() || this.array == null) {
      System.out.println("no esta el libro en la tienda ");
    }

    Libro l1 = buscaLibro(this.array, titulo);
    if (l1 == null) {
      System.out.println("no esta este  libro ");

    } else {
      l1.setTitulo(titulo);
    }
  }

  public Double calculaPrecioTotal(List<Libro> array) {
    if (array == null || array.isEmpty()) {
      return 0.0; // si no hago esto y es nulo me rompe el codigo exception null pointer exeption
    }
    double res = 0;
    for (Libro libro : array) {
      res = libro.getPrecio() + res;

    }
    return res;
  }

  public Integer cantidadDeLibros(List<Libro> array) {
    if (array == null || array.isEmpty()) {
      return 0;
    }
    int cont = array.size();
    return cont;
  }

  public Libro MasCaro(List<Libro> array) {

    if (array == null || array.isEmpty()) {
      return null;
    }
    Libro l1 = new Libro();
    l1 = array.get(0);
    for (Libro libro : array) {
      if (libro.getPrecio() > l1.getPrecio())
        l1 = libro;
    }
    return l1;
  }

  public Libro masBarato(List<Libro> array) {

    if (array == null || array.isEmpty()) {
      return null;
    }
    Libro l1 = new Libro();
    l1 = array.get(0);
    for (Libro libro : array) {

      if (libro.getPrecio() < l1.getPrecio()) {
        l1 = libro;
      }
    }
    return l1;
  }
}
