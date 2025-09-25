public class Auto extends Vehiculo {
  private int numeroPuertas;

  public Auto(String marca, String modelo, int numeroPuertas) {
    super(marca, modelo);
    this.numeroPuertas = numeroPuertas;
  }

  @Override
  public void acelerar(float incremento) {
    System.out.println(
        "El auto " + marca + " " + modelo + " está acelerando a la siguiente velocidad: " + incremento + " km/h");
  }

  public int getNumeroPuertas() {
    return numeroPuertas;
  }

  public void setNumeroPuertas(int numeroPuertas) {
    this.numeroPuertas = numeroPuertas;
  }
}
