package com.guia;

public  class EmpleadoTiempoCompleto extends Empleado {

  public EmpleadoTiempoCompleto() {

  }

  public EmpleadoTiempoCompleto(String nombre, Double salario) {
    super(nombre, salario);

  }

  @Override
  public double calculaSalario() {
    return salario;
  }
}
