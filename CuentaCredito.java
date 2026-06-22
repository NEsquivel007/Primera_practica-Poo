import java.time.LocalDate;
import java.util.Objects;

public class CuentaCredito extends Cuenta {

    private double limiteCredito;
    private String tipo;

    public CuentaCredito(String numeroCuenta,
                         LocalDate fechaEmision, LocalDate fechaVencimiento,
                         double porcentajeInteres, Cliente titular,
                         double limiteCredito, String tipo) {
        super(numeroCuenta, 0, fechaEmision, fechaVencimiento,
                porcentajeInteres, titular);
        this.limiteCredito = limiteCredito;
        this.tipo          = tipo;
    }

    public double getLimiteCredito() { return limiteCredito; }
    public String getTipo()          { return tipo; }

    public void setLimiteCredito(double limiteCredito) {
        this.limiteCredito = limiteCredito;
    }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public boolean realizarAbono(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: cuenta vencida.");
            return false;
        }
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
            return false;
        }
        double nuevoSaldo = getSaldo() - monto;
        if (nuevoSaldo < 0) {
            System.out.println("Abono rechazado: no se puede abonar más de lo adeudado.");
            return false;
        }
        setSaldo(nuevoSaldo);
        System.out.printf("Abono exitoso. Saldo actual (deuda): $%.2f%n", getSaldo());
        return true;
    }

    @Override
    protected boolean ejecutarPago(double monto) {
        double nuevoSaldo = getSaldo() + monto;
        if (nuevoSaldo > limiteCredito) {
            System.out.printf(
                    "Pago rechazado: supera el límite de crédito ($%.2f).%n", limiteCredito);
            return false;
        }
        setSaldo(nuevoSaldo);
        System.out.printf("Pago exitoso. Deuda actual: $%.2f%n", getSaldo());
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CuentaCredito)) return false;
        CuentaCredito cc = (CuentaCredito) o;
        return super.equals(o) && Objects.equals(tipo, cc.tipo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tipo);
    }

    @Override
    public String toString() {
        return "CuentaCredito{" +
                "numeroCuenta='" + getNumeroCuenta() + "'" +
                ", saldo(deuda)=" + getSaldo() +
                ", limiteCredito=" + limiteCredito +
                ", tipo='" + tipo + "'" +
                ", fechaVencimiento=" + getFechaVencimiento() +
                ", porcentajeInteres=" + getPorcentajeInteres() +
                ", titular='" + getTitular().getNombreCompleto() + "'}";
    }
}