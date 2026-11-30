import java.util.concurrent.atomic.AtomicInteger;

public final class ConexionSimulada {
    private static final AtomicInteger PROXIMO_ID = new AtomicInteger(1);
    private final int id = PROXIMO_ID.getAndIncrement();
    private boolean abierta;
    private int operaciones;

    public void abrir() {
        if (!abierta) {
            abierta = true;
            System.out.println("Conexión física simulada #" + id + " abierta.");
        }
    }
    public String consultar(String sql) {
        verificarAbierta();
        operaciones++;
        return "Resultado de consulta [conexión #" + id + "]: " + sql;
    }
    public String actualizar(String sql) {
        verificarAbierta();
        operaciones++;
        return "Actualización ejecutada [conexión #" + id + "]: " + sql;
    }
    public boolean estaAbierta() { return abierta; }
    public int getOperaciones() { return operaciones; }
    private void verificarAbierta() {
        if (!abierta) throw new IllegalStateException("La conexión está cerrada");
    }
}
