
package david;

public abstract class EmpleadoContratista extends Empleado {
  public Integer horas;
  public Double presupuesto;

  public EmpleadoContratista(String nombre, Double salario, Integer horas, Double presupuesto) {
    super(nombre, salario);
    this.horas = horas;
    this.presupuesto = presupuesto;
  }

}
