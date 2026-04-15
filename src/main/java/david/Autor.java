package david;

public class Autor {

  private String nombre;
  private String apellido;
  private String email;
  private Character genero;

  public Autor(String nombre, String apellido, String email, Character genero) {
    this.nombre = nombre;
    this.apellido = apellido;
    this.email = email;
    this.genero = genero;
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return "Autor{nombre" + nombre + ",apellido" + apellido + ",email" + email + ",genero" + genero + "}";
  }
}
