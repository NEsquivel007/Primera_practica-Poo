import java.time.LocalDate;
import java.util.Objects;

public abstract class Cuenta {
    private String numeroCuenta;
    private double saldo;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private double porcentajeInteres;
    private Cliente titular;

    public Cuenta(String numeroCuenta, double saldo,
                  LocalDate fechaEmision, LocalDate fechaVencimiento,
                  double porcentajeInteres, Cliente titular) {
        this.numeroCuenta      = numeroCuenta;
        this.saldo             = saldo;
        this.fechaEmision      = fechaEmision;
        this.fechaVencimiento  = fechaVencimiento;
        this.porcentajeInteres = porcentajeInteres;
        this.titular           = titular;
    }

    public String getNumeroCuenta()        { return numeroCuenta; }
    public double getSaldo()               { return saldo; }
    public LocalDate getFechaEmision()     { return fechaEmision; }
    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public double getPorcentajeInteres()   { return porcentajeInteres; }
    public Cliente getTitular()            { return titular; }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
    protected void setSaldo(double saldo) { this.saldo = saldo; }
    public void setFechaEmision(LocalDate fechaEmision) {
        this.fechaEmision = fechaEmision;
    }
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    public void setPorcentajeInteres(double porcentajeInteres) {
        this.porcentajeInteres = porcentajeInteres;
    }
    public void setTitular(Cliente titular) { this.titular = titular; }

    public boolean estaVencida() {
        return !LocalDate.now().isAfter(fechaVencimiento);
    }

    public void generarIntereses() {
        double interes = saldo * (porcentajeInteres / 100.0);
        saldo += interes;
        System.out.printf("Interés generado: $%.2f | Nuevo saldo: $%.2f%n", interes, saldo);
    }

    public boolean realizarPago(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: la cuenta " + numeroCuenta + " está vencida.");
            return false;
        }
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
            return false;
        }
        return ejecutarPago(monto);
    }

    protected abstract boolean ejecutarPago(double monto);

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cuenta)) return false;
        Cuenta c = (Cuenta) o;
        return Objects.equals(numeroCuenta, c.numeroCuenta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroCuenta);
    }

    @Override
    public String toString() {
        return "Cuenta{numeroCuenta='" + numeroCuenta + "'" +
                ", saldo=" + saldo +
                ", fechaEmision=" + fechaEmision +
                ", fechaVencimiento=" + fechaVencimiento +
                ", porcentajeInteres=" + porcentajeInteres + "}";
    }
}