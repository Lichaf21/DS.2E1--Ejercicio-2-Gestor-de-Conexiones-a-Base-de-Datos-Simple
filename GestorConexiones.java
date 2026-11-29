public final class GestorConexiones {
    private static final GestorConexiones INSTANCIA = new GestorConexiones();
    private final ConexionSimulada conexion = new ConexionSimulada();

    private GestorConexiones() { conexion.abrir(); }
    public static GestorConexiones getInstancia() { return INSTANCIA; }
    public String ejecutarConsulta(String sql) { return conexion.consultar(sql); }
    public String ejecutarActualizacion(String sql) { return conexion.actualizar(sql); }
    public boolean conexionActiva() { return conexion.estaAbierta(); }
    public int operacionesEjecutadas() { return conexion.getOperaciones(); }
}
