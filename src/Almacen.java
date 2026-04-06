import java.util.*;

public class Almacen {
    private Paquete[][] muellefisico = new Paquete[3][3];
    private HashSet<String> registroSeguridad = new HashSet<>();
    private ArrayList<Paquete> colaSalida = new ArrayList<>();
    private HashMap<String, Integer> estadisticas = new HashMap<>();

    public void recepcionarPaquete(Paquete p, int fila, int col) {
        if (!registroSeguridad.contains(p.getCodigo()) && muellefisico[fila][col] == null) {
            muellefisico[fila][col] = p;
            registroSeguridad.add(p.getCodigo());
            System.out.println("Paqeuete " + p.getCodigo() + " almacenado.");
        } else {
            System.out.println("Error: El código ya existe o  la posición está ocupada.");
        }
    }

    public void enviarCamion(int fila, int col) {
        Paquete p = muellefisico[fila][col];
        if (p != null) {
            muellefisico[fila][col] = null;
            colaSalida.add(p);

            estadisticas.put(p.getDestino(), estadisticas.getOrDefault(p.getDestino(), 0) + 1);
            System.out.println("Paquete enviado a la cola: " + p.getCodigo());
        }
    }

    public void mantenimientoSeguridad(double pesoMaximo) {
        Iterator<Paquete> it = colaSalida.iterator();
        while (it.hasNext()) {
            if (it.next().getPeso() > pesoMaximo) {
                it.remove();
                System.out.println("Paqeuete eliminado por exceso de peso.");
            }
        }
    }

    public void mostrarInforme() {
        System.out.println("\nInforme de envíos por destino");
        for (Map.Entry<String, Integer> entry : estadisticas.entrySet()) {
            System.out.println("Destino: " + entry.getKey() + " | Cantidad: " + entry.getValue());
        }
    }
}
