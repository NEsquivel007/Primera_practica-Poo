import java.util.Objects;

public class Administrador extends Usuario {

    public Administrador(String nombreCompleto, String cedula,
                         String correoElectronico, String contrasenia) {
        super(nombreCompleto, cedula, correoElectronico, contrasenia);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Administrador)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode());
    }

    @Override
    public String toString() {
        return "Administrador{" +
                "nombreCompleto='" + getNombreCompleto() + "'" +
                ", cedula='" + getCedula() + "'" +
                ", correoElectronico='" + getCorreoElectronico() + "'}";
    }
}