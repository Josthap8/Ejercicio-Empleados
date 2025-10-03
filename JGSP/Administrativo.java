public class Administrativo extends Empleado {
    private int horasExtra;

    public Administrativo(String nombre, int id, double salarioBase, int horasExtra) {
        super(nombre, id, salarioBase);
        this.horasExtra = horasExtra;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + (horasExtra * 200);
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Admin: " + nombre + "  ID: " + id + 
                           "Horas extra: " + horasExtra + 
                           "Salario total: " + calcularSalario());
    }
}
