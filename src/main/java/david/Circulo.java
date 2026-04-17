package david;

import java.awt.Color;

public class Circulo {

  private Double radio = 1.0;
  private Color color = Color.RED;

  public Circulo(Double radio, Color color) {
    this.radio = radio;
    this.color = color;
  }

  public Double getRadio() {
    return radio;
  }

  public void setRadio(Double radio) {
    this.radio = radio;
  }

  double CalcularArea() {
    return Math.PI * this.radio;
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub

    return "Circulo {" + "radio=" + radio + ", color=" + color + ", area='" + this.CalcularArea() + "}";
  }
}
