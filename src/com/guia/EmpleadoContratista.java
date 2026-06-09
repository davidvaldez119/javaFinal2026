public  class EmpleadoContratista extends Empleado {
  private Integer horas;
  private Double presupuestoPorObra;

  public EmpleadoContratista() {

  }

  public EmpleadoContratista(String nombre, Double salario, Integer horas, Double presupuestoPorObra) {
    super(nombre, salario);
    this.horas = horas;
    this.presupuestoPorObra = presupuestoPorObra;
  }

  // getters
  public Integer getHoras() {
    return horas;
  }

  public Double getPresupuestoPorObra() {
    return presupuestoPorObra;
  }

  // setters
  public void setHoras(Integer horas) {
    this.horas = horas;
  }

  public void setPresupuestoPorObra(Double presupuestoPorObra) {
    this.presupuestoPorObra = presupuestoPorObra;
  }

  @Override
  public double calculaSalario() {
    return this.presupuestoPorObra;
  }
}
