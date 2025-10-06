public class TransporteTerrestre extends Transporte {
    @Override
    public double calcularTarifa(double distanciaKm, double pesoKg, double volumeM3) {
        return 10.0 + (1.5 * distanciaKm);  
    }
}