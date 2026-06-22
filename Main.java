import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("  SISTEMA BANCARIO - DEMOSTRACIÓN POO");

        // ── 1. Validación de contraseñas ─────────────────────────────
        System.out.println("--- Validación de contraseñas ---");
        System.out.println("'abc' válida: "       + Usuario.validarContrasenia("abc"));
        System.out.println("'Admin@123' válida: " + Usuario.validarContrasenia("Admin@123"));
        System.out.println();

        // ── 2. Administrador ─────────────────────────────────────────
        System.out.println("--- Administrador ---");
        Administrador admin = new Administrador(
                "Carlos Méndez", "1-0001-0001",
                "admin@banco.cr", "Admin@123"
        );
        System.out.println(admin);
        System.out.println("Autenticación correcta: " +
                admin.autenticar("admin@banco.cr", "Admin@123"));
        System.out.println("Autenticación incorrecta: " +
                admin.autenticar("admin@banco.cr", "wrongpass"));
        System.out.println();

        // ── 3. Clientes ──────────────────────────────────────────────
        System.out.println("--- Clientes ---");
        Cliente cliente1 = new Cliente(
                "Ana Rodríguez", "1-0002-0001",
                "ana@correo.cr", "Cliente@456",
                "Femenino", "Ingeniera", "San José, Costa Rica"
        );
        Cliente cliente2 = new Cliente(
                "Luis Vargas", "1-0002-0002",
                "luis@correo.cr", "Luis#789X",
                "Masculino", "Contador", "Alajuela, Costa Rica"
        );
        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println();

        // ── 4. CuentaAhorro ──────────────────────────────────────────
        System.out.println("--- CuentaAhorro ---");
        CuentaAhorro ahorro = new CuentaAhorro(
                "AHO-001", 500.0,
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2027, 1, 1),
                3.5, cliente1
        );
        cliente1.agregarCuenta(ahorro);
        System.out.println(ahorro);
        ahorro.realizarDeposito(200.0);
        ahorro.realizarPago(100.0);
        ahorro.realizarPago(550.0);   // Rechazado: quedaría bajo $100
        ahorro.generarIntereses();
        System.out.println();

        // ── 5. CuentaDebito ──────────────────────────────────────────
        System.out.println("--- CuentaDebito ---");
        CuentaDebito debito = new CuentaDebito(
                "DEB-001", 300.0,
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2027, 6, 1),
                1.5, cliente1
        );
        cliente1.agregarCuenta(debito);
        System.out.println(debito);
        debito.realizarDeposito(150.0);
        debito.realizarPago(400.0);
        debito.realizarPago(100.0);   // Rechazado: saldo negativo
        debito.generarIntereses();
        System.out.println();

        // ── 6. CuentaCredito ─────────────────────────────────────────
        System.out.println("--- CuentaCredito ---");
        CuentaCredito credito = new CuentaCredito(
                "CRE-001",
                LocalDate.of(2024, 1, 1),
                LocalDate.of(2027, 12, 31),
                2.0, cliente2,
                1000.0, "Cashback"
        );
        cliente2.agregarCuenta(credito);
        System.out.println(credito);
        credito.realizarPago(400.0);    // Aumenta deuda
        credito.realizarPago(700.0);    // Rechazado: supera límite
        credito.realizarAbono(200.0);   // Reduce deuda
        credito.realizarAbono(300.0);   // Rechazado: más de lo adeudado
        credito.generarIntereses();
        System.out.println();

        // ── 7. Cuenta vencida ─────────────────────────────────────────
        System.out.println("--- Cuenta vencida ---");
        CuentaDebito vencida = new CuentaDebito(
                "DEB-OLD", 500.0,
                LocalDate.of(2020, 1, 1),
                LocalDate.of(2021, 1, 1),
                1.0, cliente2
        );
        cliente2.agregarCuenta(vencida);
        vencida.realizarPago(50.0);     // Bloqueado
        System.out.println();

        // ── 8. Equals ─────────────────────────────────────────────────
        System.out.println("--- Equals ---");
        Cliente clienteCopia = new Cliente(
                "Ana Rodríguez", "1-0002-0001",
                "ana@correo.cr", "Cliente@456",
                "Femenino", "Ingeniera", "San José"
        );
        System.out.println("cliente1 equals clienteCopia: " + cliente1.equals(clienteCopia));
        System.out.println("cliente1 equals cliente2: "     + cliente1.equals(cliente2));
        System.out.println();

        // ── 9. Reportes ───────────────────────────────────────────────
        System.out.println("--- Reporte cliente1 ---");
        cliente1.imprimirReporteCuentas();
        System.out.println();

        System.out.println("--- Reporte cliente2 ---");
        cliente2.imprimirReporteCuentas();
        System.out.println();

        // ── 10. Lista de clientes (administrador) ─────────────────────
        System.out.println("--- Lista de todos los clientes ---");
        Cliente[] clientes = { cliente1, cliente2 };
        for (Cliente c : clientes) {
            System.out.println(c);
        }

        System.out.println("\n========================================");
        System.out.println("         FIN DE LA DEMOSTRACIÓN");
    }
}