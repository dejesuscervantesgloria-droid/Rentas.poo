import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Renta implements Comparable<Renta> {
    // Atributos
    private LocalDate fecha;      // Fecha de registro de la renta
    private LocalDate inicio;     // Fecha de inicio
    private LocalDate fin;        // Fecha de fin
    private Vehiculo vehiculo;
    private Cliente cliente;
    private float montoTotal;

    // Constructor
    public Renta(LocalDate fecha, LocalDate inicio, LocalDate fin,
                 Vehiculo vehiculo, Cliente cliente) {
        this.fecha = fecha;
        this.inicio = inicio;
        this.fin = fin;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
        this.montoTotal = calcularMontoTotal();
    }

    // Método para calcular el monto total aplicando reglas de negocio
    public float calcularMontoTotal() {
        // Calcular días de renta
        long dias = ChronoUnit.DAYS.between(inicio, fin);
        if (dias <= 0) {
            dias = 1; // Mínimo 1 día
        }

        float montoBase = vehiculo.getCostoPorDia() * dias;

        // Regla 1: Si se renta más de 7 días → 10% de descuento
        if (dias > 7) {
            montoBase = montoBase * 0.9f; // 10% descuento
        }

        float montoTotal = montoBase;

        // Regla 2: Si es motocicleta → 5% adicional de descuento por día
        if (vehiculo instanceof Motocicleta) {
            montoTotal = montoBase * 0.95f; // 5% descuento adicional
        }

        // Regla 3: Si es camioneta 4x4 → 15% de cargo adicional por seguro obligatorio
        if (vehiculo instanceof Camioneta) {
            Camioneta camioneta = (Camioneta) vehiculo;
            if (camioneta.getTraccion().equals("4x4")) {
                montoTotal = montoTotal * 1.15f; // 15% cargo adicional
            }
        }

        return montoTotal;
    }

    // Método para actualizar el monto total cuando cambian fechas o vehículo
    public void actualizarMontoTotal() {
        this.montoTotal = calcularMontoTotal();
    }

    // Getters
    public LocalDate getFecha() {
        return fecha;
    }

    public LocalDate getInicio() {
        return inicio;
    }

    public LocalDate getFin() {
        return fin;
    }

    public Vehiculo getVehiculo() {
        return vehiculo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public float getMontoTotal() {
        return montoTotal;
    }

    // Setters
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public void setInicio(LocalDate inicio) {
        this.inicio = inicio;
        actualizarMontoTotal();
    }

    public void setFin(LocalDate fin) {
        this.fin = fin;
        actualizarMontoTotal();
    }

    public void setVehiculo(Vehiculo vehiculo) {
        this.vehiculo = vehiculo;
        actualizarMontoTotal();
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    // Implementación de Comparable - orden natural por fecha de inicio
    @Override
    public int compareTo(Renta otra) {
        return this.inicio.compareTo(otra.inicio);
    }

    @Override
    public String toString() {
        return "Renta{" +
                "fecha=" + fecha +
                ", inicio=" + inicio +
                ", fin=" + fin +
                ", vehiculo=" + vehiculo.getPlaca() +
                ", cliente=" + cliente.getNombre() +
                ", montoTotal=" + String.format("%.2f", montoTotal) +
                '}';
    }
}