public class Main {
    public static void main(String[] args) {
        Almacen miAlmacen = new Almacen();

        miAlmacen.recepcionarPaquete(new Paquete("A1", 10.5, "Madrid"), 0, 0);
        miAlmacen.recepcionarPaquete(new Paquete("B2", 25.0, "Barcelona"), 0, 1);
        miAlmacen.recepcionarPaquete(new Paquete("C3", 5.2, "Madrid"), 1, 1);
        miAlmacen.recepcionarPaquete(new Paquete("A1", 10.5, "Valencia"), 2, 2);

        miAlmacen.enviarCamion(0, 0);
        miAlmacen.enviarCamion(0, 1);

        miAlmacen.mantenimientoSeguridad(20.0);

        miAlmacen.mostrarInforme();

    }
}
