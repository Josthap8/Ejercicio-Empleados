public class Main {
    public static void main(String[] args) {
        Empleado[] lista = new Empleado[3];

        lista[0] = new Gerente("Carlos", 1, 5000, 2000);
        lista[1] = new Desarrollador("Ana", 2, 3000, 3);
        lista[2] = new Administrativo("Luis", 3, 2500, 10);

        GestionPersonal.generarInforme(lista);
    }
}
