
public abstract class Vehiculo implements Comparable<Vehiculo> {

    private String placa;
    private String marca;
    private String modelo;
    private int año;
    private float costoPorDia;


    public Vehiculo(String placa, String marca, String modelo, int año, float costoPorDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.año = año;
        this.costoPorDia = costoPorDia;
    }


    public String getPlaca() {
        return placa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAño() {
        return año;
    }

    public float getCostoPorDia() {
        return costoPorDia;
    }


    public void setCostoPorDia(float costoPorDia) {
        this.costoPorDia = costoPorDia;
    }


    @Override
    public int compareTo(Vehiculo otro) {
        return this.placa.compareTo(otro.placa);
    }

    @Override
    public String toString() {
        return "Vehículo{" +
                "placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", año=" + año +
                ", costoPorDia=" + costoPorDia +
                '}';
    }
}