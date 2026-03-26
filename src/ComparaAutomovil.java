
import java.util.Comparator;

public class ComparaAutomovil {

    public static Comparator<Automovil> porTipoTransmision =
            (a1, a2) -> {
                // Manual antes que automática
                if (a1.getTipoTransmision().equals("manual") &&
                        a2.getTipoTransmision().equals("automática")) {
                    return -1;
                } else if (a1.getTipoTransmision().equals("automática") &&
                        a2.getTipoTransmision().equals("manual")) {
                    return 1;
                }
                return 0;
            };


}
