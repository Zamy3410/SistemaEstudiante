//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Sofia");
        e1.asignarNotas(3.9, 4.0, 5.0);

        e1.mostrarInformacion();

        System.out.println("EL PROMEDIO ES: " + e1.calcularPromedio());
        System.out.println(e1.estaAprobado(3.0));

            Estudiante e2 = new Estudiante("Laura");
            e2.asignarNotas(4.5, 2.9, 1.5);
            e2.mostrarInformacion();
            System.out.println("El promedio es: " + e2.calcularPromedio());

        System.out.println(e2.estaAprobado(3.0));

    }
}