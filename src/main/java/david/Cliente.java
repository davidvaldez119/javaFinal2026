package david;

import java.util.UUID;

public class Cliente {

  private String id;
  private String nombre;
  private Double porcDesc;

  public Cliente(String nombre, Double porcDesc) {
    this.id = UUID.randomUUID().toString();
    this.nombre = nombre;
    this.porcDesc = porcDesc;
  }

  public String getId() {
    return id;
  }

  public String getNombre() {
    return nombre;
  }

  public Double getPorcDesc() {
    return porcDesc;
  }

  public void setId(String id) {
    this.id = id;
  }

  public void setNombre(String nombre) {
    this.nombre = nombre;
  }

  public void setPorcDesc(Double porcDesc) {
    this.porcDesc = porcDesc;
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return "Empleado {" + "id=" + id + ", nombre=" + nombre + ", porcDesc='" + porcDesc + "}";

  }
}
