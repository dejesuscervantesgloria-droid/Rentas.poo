public class Motocicleta extends Vehiculo {

    private int cilindrada;
    private String tipo;
    private boolean incluyeCasco;


    public Motocicleta(String placa, String marca, String modelo, int año, float costoPorDia,
                       int cilindrada, String tipo, boolean incluyeCasco) {
        super(placa, marca, modelo, año, costoPorDia);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
        this.incluyeCasco = incluyeCasco;
    }


    public int getCilindrada() {
    return cilindrada;
    }

    public String getTipo() {

        return tipo;
    }

    public boolean isIncluyeCasco() {

        return incluyeCasco;
    }


    public void setCilindrada(int cilindrada) {

        this.cilindrada = cilindrada;
    }

    public void setTipo(String tipo) {

        this.tipo = tipo;
    }

    public void setIncluyeCasco(boolean incluyeCasco) {

        this.incluyeCasco = incluyeCasco;
    }

    @Override
    public String toString() {
        return "Motocicleta{" +
                "placa='" + getPlaca() + '\'' +
                ", marca='" + getMarca() + '\'' +
                ", modelo='" + getModelo() + '\'' +
                ", año=" + getAño() +
                ", costoPorDia=" + getCostoPorDia() +
                ", cilindrada=" + cilindrada +
                ", tipo='" + tipo + '\'' +
                ", incluyeCasco=" + incluyeCasco +
                '}';
    }
}