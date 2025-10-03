public class Desarrollador extends Empleado {
    private int proyectos;

    public Desarrollador(String nombre, int id, double salarioBase, int proyectos) {
        super(nombre, id, salarioBase);
        this.proyectos = proyectos;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (proyectos * 500);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Dev: " + nombre + "  ID: " + id + 
                           "Proyectos: " + proyectos + 
                           "Salario total: " + calcularSalario());
    }
}
