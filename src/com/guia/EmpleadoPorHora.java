package com.guia;

public class EmpleadoPorHora extends Empleado {
  private double precioHora;
  private Integer horas;

  public EmpleadoPorHora() {

  }

  public EmpleadoPorHora(String nombre, Double salario, double precioHora, Integer horas) {
    super(nombre, salario);
    this.precioHora = precioHora;
    this.horas = horas;
  }

  // getters
  public double getPrecioHora() {
    return precioHora;
  }

  public Integer getHoras() {
    return horas;
  }

  // setters
  public void setPrecioHora(double precioHora) {
    this.precioHora = precioHora;

  }

  public void setHoras(Integer horas) {
    this.horas = horas;
  }

  @Override
  public double calculaSalario() {
    return this.horas * this.precioHora;
  }

}
