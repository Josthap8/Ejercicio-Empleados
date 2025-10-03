public class GestionPersonal {
    public static void generarInforme(Empleado[] empleados) {
        System.out.println("    INFORME DE EMPLEADOS    ");
        for (Empleado e : empleados) {
            e.mostrarInfo();
        }
        System.out.println("                    ");
    }
}
