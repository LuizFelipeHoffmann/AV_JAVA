public class TransporteAereo extends Transporte {
    @Override
    public double calcularTarifa(double distanciaKm, double pesoKg, double volumeM3) {
        return 30.0 + (8.0 * 12.5); 
    }
}
