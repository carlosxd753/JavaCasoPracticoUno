public abstract class Vehiculo {
  protected String marca;
  protected String modelo;
  protected float velocidad;

  public Vehiculo(String marca, String modelo) {
    this.marca = marca;
    this.modelo = modelo;
    this.velocidad = 0;
  }

  public abstract void acelerar(float incremento);

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public String getModelo() {
    return modelo;
  }

  public void setModelo(String modelo) {
    this.modelo = modelo;
  }

  public float getVelocidad() {
    return velocidad;
  }

  public void setVelocidad(float velocidad) {
    this.velocidad = velocidad;
  }
}