public class Moto extends Vehiculo {
  private int cilindradaMotor;

  public Moto(String marca, String modelo, int cilindradaMotor) {
    super(marca, modelo);
    this.cilindradaMotor = cilindradaMotor;
  }

  @Override
  public void acelerar(float incremento) {
    System.out.println(
        "La moto " + marca + " " + modelo + " está acelerando a la siguiente velocidad: " + incremento + " km/h");
  }

  public int getCilindradaMotor() {
    return cilindradaMotor;
  }

  public void setCilindradaMotor(int cilindradaMotor) {
    this.cilindradaMotor = cilindradaMotor;
  }
}
