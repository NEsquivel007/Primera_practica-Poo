import java.util.Objects;

public abstract class Usuario {
    private String nombreCompleto;
    private String cedula;
    private String correoElectronico;
    private String contrasenia;

    public Usuario(String nombreCompleto, String cedula,
                   String correoElectronico, String contrasenia) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.correoElectronico = correoElectronico;
        this.contrasenia = contrasenia;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public String getCedula() { return cedula; }
    public String getCorreoElectronico() { return correoElectronico; }
    public String getContrasenia() { return contrasenia; }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }
    public void setCedula(String cedula) {
        this.cedula = cedula;
    }
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }
    public void setContrasenia(String contrasenia) {
        this.contrasenia = contrasenia;
    }

    public static boolean validarContrasenia(String contrasenia) {
        if (contrasenia == null || contrasenia.length() < 8) return false;
        boolean tieneMayuscula = false;
        boolean tieneMinuscula = false;
        boolean tieneDigito    = false;
        boolean tieneEspecial  = false;
        String especiales = "!@#$%^&*()-_=+[]{}|;:',.<>?/`~";
        for (char c : contrasenia.toCharArray()) {
            if (Character.isUpperCase(c))        tieneMayuscula = true;
            else if (Character.isLowerCase(c))   tieneMinuscula = true;
            else if (Character.isDigit(c))       tieneDigito    = true;
            else if (especiales.indexOf(c) >= 0) tieneEspecial  = true;
        }
        return tieneMayuscula && tieneMinuscula && tieneDigito && tieneEspecial;
    }

    public boolean autenticar(String correo, String clave) {
        return this.correoElectronico.equals(correo)
                && this.contrasenia.equals(clave);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Usuario)) return false;
        Usuario u = (Usuario) o;
        return Objects.equals(cedula, u.cedula);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }

    @Override
    public String toString() {
        return "Usuario{nombreCompleto='" + nombreCompleto + "'" +
                ", cedula='" + cedula + "'" +
                ", correoElectronico='" + correoElectronico + "'}";
    }
}