import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Transporte t1 = new TransporteTerrestre();
        Transporte t2 = new TransporteAereo();
        Transporte t3 = new TransporteMaritimo();

        double distancia = 250.0;
        double peso = 12.5;
        double volume = 2.0;

        System.out.println(String.format(Locale.US, "TransporteTerrestre -> R$ %.2f",
                t1.calcularTarifa(distancia, peso, volume)));
        System.out.flush();

        System.out.println(String.format(Locale.US, "TransporteAereo -> R$ %.2f",
                t2.calcularTarifa(distancia, peso, volume)));
        System.out.flush();

        System.out.println(String.format(Locale.US, "TransporteMaritimo -> R$ %.2f",
                t3.calcularTarifa(distancia, peso, volume)));
        System.out.flush();
    }
}
