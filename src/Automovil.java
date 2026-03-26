

public class Automovil extends Vehiculo {

    private int numeroPuertas;
    private String tipoTransmision;
    private int capacidadPasajeros;


    public Automovil(String placa, String marca, String modelo, int año, float costoPorDia,
                     int numeroPuertas, String tipoTransmision, int capacidadPasajeros) {
        super(placa, marca, modelo, año, costoPorDia);
        this.numeroPuertas = numeroPuertas;
        this.tipoTransmision = tipoTransmision;
        this.capacidadPasajeros = capacidadPasajeros;
    }


    public int getNumeroPuertas() {
        return numeroPuertas;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public int getCapacidadPasajeros() {
        return capacidadPasajeros;
    }


    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }

    public void setCapacidadPasajeros(int capacidadPasajeros) {
        this.capacidadPasajeros = capacidadPasajeros;
    }

    @Override
    public String toString() {
        return "Automóvil{" +
                "placa='" + getPlaca() + '\'' +
                ", marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", año=" + getAño() +
                ", costoPorDia=" + getCostoPorDia() +
                ", numeroPuertas=" + numeroPuertas +
                ", tipoTransmision='" + tipoTransmision + '\'' +
                ", capacidadPasajeros=" + capacidadPasajeros +
                '}';
    }
}