package david;

import java.util.UUID;
import java.time.LocalDateTime;

public class Factura {
  private String id;
  private Cliente cliente;
  private LocalDateTime fechaEmision;

  public Cliente getCliente() {
    return cliente;
  }

  public LocalDateTime getFechaEmision() {
    return fechaEmision;
  }

  public String getId() {
    return id;
  }

  public void setCliente(Cliente cliente) {
    this.cliente = cliente;
  }

  public void setFechaEmision(LocalDateTime fechaEmision) {
    this.fechaEmision = fechaEmision;
  }

  public void setId(String id) {
    this.id = id;
  }

  public Factura(Cliente cliente) {
    this.id = UUID.randomUUID().toString();
    this.fechaEmision = LocalDateTime.now();
    this.cliente = cliente;
  }

  public double Descuento(double monto) {
    return monto - monto * this.cliente.getPorcDesc();
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub
    return "Factura{" + "id=" + id + ", cliente =" + cliente + ",fechaEmision" + fechaEmision + "}";

  }
}
