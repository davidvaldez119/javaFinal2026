package david;

public class EmpleadoPorHora extends Empleado {

  private Integer horas;
  private Double precioHora;

  public EmpleadoPorHora(String nombre, Double salario, Integer horas, Double precioHora) {
    super(nombre, salario);
    this.horas = horas;
    this.precioHora = precioHora;
  }

  public double CalculaSalario() {
    return this.horas * this.precioHora;
  }
}
