public class Main {
    public static void main(String[] args) {
        GestorConexiones moduloInventario = GestorConexiones.getInstancia();
        GestorConexiones moduloInformes = GestorConexiones.getInstancia();
        System.out.println(moduloInventario.ejecutarConsulta("SELECT nombre FROM productos"));
        System.out.println(moduloInformes.ejecutarActualizacion("UPDATE productos SET stock = 12"));
        System.out.println("Mismo gestor: " + (moduloInventario == moduloInformes));
        System.out.println("Conexión activa: " + moduloInventario.conexionActiva()
                + "; operaciones por la única conexión: " + moduloInformes.operacionesEjecutadas());
    }
}
