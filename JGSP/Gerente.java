public class Gerente extends Empleado {
    private double bonoAnual;

    public Gerente(String nombre, int id, double salarioBase, double bonoAnual) {
        super(nombre, id, salarioBase);
        this.bonoAnual = bonoAnual;
    }

    @Override
    public double calcularSalario() {
        return salarioBase + bonoAnual;
    }

    @Override
    public void mostrarInfo() {
        System.out.println("Gerente: " + nombre + "  ID: " + id + 
                           "  Salario total: " + calcularSalario());
    }
}
