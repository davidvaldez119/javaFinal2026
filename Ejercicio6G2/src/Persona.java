public class Persona {

  private String dni;
  private String nombre;
  private Integer edad;
  
  public Persona(){}
  
  public Persona(String dni, String nombre, Integer edad) {
    this.dni = dni;
    this.edad = edad;
    this.nombre = nombre;
  }

  public String getDni() {
    return dni;
  }

  public void setEdad(Integer edad) {
    this.edad = edad;
  }

  public String getNombre() {
    return nombre;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public Integer getEdad() {
    return edad;
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return super.toString();
  }

}
