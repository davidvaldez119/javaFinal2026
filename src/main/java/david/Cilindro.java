package david;

import java.awt.Color;

public class Cilindro extends Circulo {
  // private Color color;
  private Double altura;
  // private Double radio;

  public Cilindro(Double radio, Color color, Double altura) {
    super(radio, color);
    this.altura = altura;
  }

  public double Volumen() {
    return super.CalcularArea() * this.altura;
  }

  public double CalcularAreaLateral() {
    return 2 * Math.PI * this.altura + 2 * super.CalcularArea();
  }

  @Override
  public String toString() {
    // TODO Auto-generated method stub

    return super.toString() +
        ", altura=" + altura +
        ", volumen=" + Volumen();
  }
}
