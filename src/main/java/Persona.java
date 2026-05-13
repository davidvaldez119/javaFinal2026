//package guia4;

public class Persona {

  private String nombre;
  private int edad;
  private Double dni;
  private char genero;
  private Double peso;
  private Double altura;

  public Persona() {

  }

  public Persona(String nombre, int edad, char genero, Double dni, Double peso, Double altura) {
    this.nombre = nombre;
    this.edad = edad;
    this.genero = genero;
    this.dni = dni;
    this.peso = peso;
    this.altura = altura;
  }

  public Double getAltura() {
    return altura;
  }

  public Double getDni() {
    return dni;
  }

  public int getEdad() {
    return edad;
  }

  public char getGenero() {
    return genero;
  }

  public String getNombre() {
    return nombre;
  }

  public Double getPeso() {
    return peso;
  }

  public void setAltura(Double altura) {
    this.altura = altura;
  }

  public void setDni(Double dni) {
    this.dni = dni;
  }

  public void setEdad(int edad) {
    this.edad = edad;
  }

  public void setGenero(char genero) {
    this.genero = genero;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setPeso(Double peso) {
    this.peso = peso;
  }

  public int IMC() {
    double imt = getPeso() / (getAltura() * getAltura());
    int res;
    if (imt < 20) {
      res = -1;
    } else if (imt <= 25) {
      res = 0;
    } else {
      res = 1;
    }
    return res;
  }

  public boolean mayorOmenor() {
    boolean res = false;
    if (getEdad() >= 18) {
      res = true;
    }
    return res;
  }

  public char compruebaSexo() {
    if (getGenero() == 'h' || getGenero() == 'm') {
      return getGenero();
    } else {
      return 'H';
    }
  }

  @java.lang.Override
  public java.lang.String toString() {
    return "Persona{" +
            "nombre='" + nombre + '\'' +
            ", edad=" + edad +
            ", dni=" + dni +
            ", genero=" + genero +
            ", peso=" + peso +
            ", altura=" + altura +
            '}';
  }
}
