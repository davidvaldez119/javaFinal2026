package guia4;

import java.time.LocalDate;

public class Libro {

  private String titulo;
  private String autor;
  private Double precio;
  private LocalDate fecha;

  public Libro(){

  }

  public Libro(String titulo, String autor, Double precio, LocalDate fecha) {
    this.autor = autor;
    this.fecha = fecha;
    this.precio = precio;
    this.titulo = titulo;
  }

  public String getTitulo() {
    return titulo;
  }

  public String getAutor() {
    return autor;
  }

  public Double getPrecio() {
    return precio;
  }

  public LocalDate getFecha() {
    return fecha;
  }

  public void setTitulo(String titulo) {
    this.titulo = titulo;
  }

  public void setAutor(String autor) {
    this.autor = autor;
  }

  public void setFecha(LocalDate fecha) {
    this.fecha = fecha;
  }

  public void setPrecio(Double precio) {
    this.precio = precio;
  }

  @Override
  public String toString() {

    return "Libro{titulo:" + titulo + " ,autor" + autor + " ,precio" + precio + " ,fecha" + fecha + "}";

  }
}
