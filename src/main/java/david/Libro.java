package david;

public class Libro {
  private String titulo;
  private Double precio;
  private Integer stock;
  private Autor autor;

  public Libro(String titulo, Double precio, Integer stock, Autor autor) {
    this.titulo = titulo;
    this.precio = precio;
    this.stock = stock;
    this.autor = autor;
  }

  public void setAutor(Autor autor) {
    this.autor = autor;
  }

  public void setPrecio(Double precio) {
    this.precio = precio;
  }

  public void setStock(Integer stock) {
    this.stock = stock;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public Autor getAutor() {
    return autor;
  }

  public Double getPrecio() {
    return precio;
  }

  public Integer getStock() {
    return stock;
  }

  public String getTitulo() {
    return titulo;
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return "Libro{titulo" + titulo + ",autor" + autor + ",precio" + precio + ",stock" + stock + "}";
  }
}
