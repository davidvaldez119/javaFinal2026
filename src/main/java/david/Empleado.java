package david;

public abstract class Empleado {

  protected String nombre;
  protected Double salario;

  protected Empleado(String nombre, Double salario) {
    this.nombre = nombre;
    this.salario = salario;
  }

  public abstract double CalculaSalario();
}
