public class TransporteMaritimo extends Transporte {
    @Override
    public double calcularTarifa(double distanciaKm, double pesoKg, double volumeM3) {
        return (120.0 * 2) + (0.2 * 130); 
    }
}
