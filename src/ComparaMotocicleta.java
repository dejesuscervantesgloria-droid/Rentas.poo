import java.util.Comparator;

public class ComparaMotocicleta {



    public static Comparator<Camioneta> porTraccion =
            (c1, c2) -> {
                if (c1.getTraccion().equals("4x4") && c2.getTraccion().equals("4x2")) {
                    return -1;
                } else if (c1.getTraccion().equals("4x2") && c2.getTraccion().equals("4x4")) {
                    return 1;
                }
                return 0;
            };

}