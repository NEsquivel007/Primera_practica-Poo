import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Cliente extends Usuario {
    private String sexo;
    private String profesion;
    private String direccion;
    private List<Cuenta> cuentas;

    public Cliente(String nombreCompleto, String cedula,
                   String correoElectronico, String contrasenia,
                   String sexo, String profesion, String direccion) {
        super(nombreCompleto, cedula, correoElectronico, contrasenia);
        this.sexo      = sexo;
        this.profesion = profesion;
        this.direccion = direccion;
        this.cuentas   = new ArrayList<>();
    }

    public String getSexo()          { return sexo; }
    public String getProfesion()     { return profesion; }
    public String getDireccion()     { return direccion; }
    public List<Cuenta> getCuentas() { return cuentas; }

    public void setSexo(String sexo)           { this.sexo = sexo; }
    public void setProfesion(String profesion) { this.profesion = profesion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
    }

    public double calcularSaldoConsolidado() {
        double total = 0;
        for (Cuenta c : cuentas) {
            if (c instanceof CuentaCredito) {
                total -= c.getSaldo();
            } else {
                total += c.getSaldo();
            }
        }
        return total;
    }

    public void imprimirReporteCuentas() {
        System.out.println("=== Reporte de cuentas de: " + getNombreCompleto() + " ===");
        for (Cuenta c : cuentas) {
            System.out.println(c);
        }
        System.out.printf("Saldo consolidado: $%.2f%n", calcularSaldoConsolidado());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Cliente)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "nombreCompleto='" + getNombreCompleto() + "'" +
                ", cedula='" + getCedula() + "'" +
                ", correoElectronico='" + getCorreoElectronico() + "'" +
                ", sexo='" + sexo + "'" +
                ", profesion='" + profesion + "'" +
                ", direccion='" + direccion + "'" +
                ", numeroCuentas=" + cuentas.size() + "}";
    }
}