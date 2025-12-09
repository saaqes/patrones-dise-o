public class Configuracion {
    private static Configuracion instancia;

    private final String nombreSistema = "Sistema de Ventas";

    private Configuracion() {}
    public static Configuracion getInstancia() {
        if (instancia == null) {
            instancia = new Configuracion();
        }
        return instancia;
    }

    public String getNombreSistema() {
        return nombreSistema;
    }
}
