public class Camion extends Vehiculo {
  private float capacidadCarga;

  public Camion(String marca, String modelo, float capacidadCarga) {
    super(marca, modelo);
    this.capacidadCarga = capacidadCarga;
  }

  @Override
  public void acelerar(float incremento) {
    System.out.println(
        "El camion " + marca + " " + modelo + " está acelerando a la siguiente velocidad: " + incremento + " km/h");
  }

  public float getCapacidadCarga() {
    return capacidadCarga;
  }

  public void setCapacidadCarga(float capacidadCarga) {
    this.capacidadCarga = capacidadCarga;
  }
}
