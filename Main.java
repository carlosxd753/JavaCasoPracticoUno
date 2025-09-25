public class Main {
  public static void main(String[] args) {
    Auto auto = new Auto("Toyota", "Corolla", 4);
    Moto moto = new Moto("Honda", "CBR500R", 500);
    Camion camion = new Camion("Volvo", "FH16", 20000);

    auto.acelerar(60);
    moto.acelerar(80);
    camion.acelerar(50);
  }
}
