
import java.util.Comparator;

public class ComparaVehiculo {

    public static Comparator<Vehiculo> porTipoYCosto =
            new Comparator<Vehiculo>() {
                @Override
                public int compare(Vehiculo v1, Vehiculo v2) {

                    int tipoCompare = v1.getClass().getSimpleName()
                            .compareTo(v2.getClass().getSimpleName());
                    if (tipoCompare != 0) {
                        return tipoCompare;
                    }

                    return Float.compare(v1.getCostoPorDia(), v2.getCostoPorDia());
                }
            };



    public static Comparator<Vehiculo> porModeloDescendente =
            (v1, v2) -> v2.getModelo().compareTo(v1.getModelo());
}