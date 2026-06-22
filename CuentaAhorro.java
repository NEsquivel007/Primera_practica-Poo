import java.time.LocalDate;
import java.util.Objects;

public class CuentaAhorro extends Cuenta {

    private static final double SALDO_MINIMO = 100.0;

    public CuentaAhorro(String numeroCuenta, double saldoInicial,
                        LocalDate fechaEmision, LocalDate fechaVencimiento,
                        double porcentajeInteres, Cliente titular) {
        super(numeroCuenta, 0, fechaEmision, fechaVencimiento,
                porcentajeInteres, titular);
        if (saldoInicial < SALDO_MINIMO) {
            throw new IllegalArgumentException(
                    "CuentaAhorro debe iniciar con al menos $" + SALDO_MINIMO);
        }
        setSaldo(saldoInicial);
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
        if (nuevoSaldo < SALDO_MINIMO) {
            System.out.printf(
                    "Pago rechazado: el saldo no puede bajar de $%.2f.%n", SALDO_MINIMO);
            return false;
        }
        setSaldo(nuevoSaldo);
        System.out.printf("Pago exitoso. Nuevo saldo: $%.2f%n", getSaldo());
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CuentaAhorro)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }

    @Override
    public String toString() {
        return "CuentaAhorro{" +
                "numeroCuenta='" + getNumeroCuenta() + "'" +
                ", saldo=" + getSaldo() +
                ", fechaVencimiento=" + getFechaVencimiento() +
                ", porcentajeInteres=" + getPorcentajeInteres() +
                ", titular='" + getTitular().getNombreCompleto() + "'}";
    }
}