import java.time.LocalDate;
import java.util.Objects;

public class CuentaDebito extends Cuenta {

    public CuentaDebito(String numeroCuenta, double saldoInicial,
                        LocalDate fechaEmision, LocalDate fechaVencimiento,
                        double porcentajeInteres, Cliente titular) {
        super(numeroCuenta, saldoInicial, fechaEmision, fechaVencimiento,
                porcentajeInteres, titular);
    }

    public boolean realizarDeposito(double monto) {
        if (estaVencida()) {
            System.out.println("Transacción bloqueada: cuenta vencida.");
            return false;
        }
        if (monto <= 0) {
            System.out.println("El monto debe ser mayor a cero.");
            return false;
        }
        setSaldo(getSaldo() + monto);
        System.out.printf("Depósito exitoso. Nuevo saldo: $%.2f%n", getSaldo());
        return true;
    }

    @Override
    protected boolean ejecutarPago(double monto) {
        double nuevoSaldo = getSaldo() - monto;
        if (nuevoSaldo < 0) {
            System.out.println("Pago rechazado: saldo insuficiente (no puede ser negativo).");
            return false;
        }
        setSaldo(nuevoSaldo);
        System.out.printf("Pago exitoso. Nuevo saldo: $%.2f%n", getSaldo());
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CuentaDebito)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }

    @Override
    public String toString() {
        return "CuentaDebito{" +
                "numeroCuenta='" + getNumeroCuenta() + "'" +
                ", saldo=" + getSaldo() +
                ", fechaVencimiento=" + getFechaVencimiento() +
                ", porcentajeInteres=" + getPorcentajeInteres() +
                ", titular='" + getTitular().getNombreCompleto() + "'}";
    }
}