package david;

public class EmpleadoTiempoCompleto extends Empleado {

  public EmpleadoTiempoCompleto(String nombre, Double salario) {
    super(nombre, salario);
  }

  @Override
  public double CalculaSalario() {
    return this.salario;
  }
}
