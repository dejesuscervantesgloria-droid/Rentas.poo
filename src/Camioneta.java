

public class Camioneta extends Vehiculo {

    private String traccion;
    private float capacidadCargaKg;
    private int numeroFilasAsientos;

    public Camioneta(String placa, String marca, String modelo, int año, float costoPorDia,
                     String traccion, float capacidadCargaKg, int numeroFilasAsientos) {
        super(placa, marca, modelo, año, costoPorDia);
        this.traccion = traccion;
        this.capacidadCargaKg = capacidadCargaKg;
        this.numeroFilasAsientos = numeroFilasAsientos;
    }


    public String getTraccion() {

        return traccion;
    }

    public float getCapacidadCargaKg() {

        return capacidadCargaKg;
    }

    public int getNumeroFilasAsientos() {

        return numeroFilasAsientos;
    }


    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }

    public void setCapacidadCargaKg(float capacidadCargaKg) {

        this.capacidadCargaKg = capacidadCargaKg;
    }

    public void setNumeroFilasAsientos(int numeroFilasAsientos) {

        this.numeroFilasAsientos = numeroFilasAsientos;
    }

    @Override
    public String toString() {
        return "Camioneta{" +
                "placa='" + getPlaca() + '\'' +
                ", marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", año=" + getAño() +
                ", costoPorDia=" + getCostoPorDia() +
                ", traccion='" + traccion + '\'' +
                ", capacidadCargaKg=" + capacidadCargaKg +
                ", numeroFilasAsientos=" + numeroFilasAsientos +
                '}';
    }
}