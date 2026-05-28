import java.util.ArrayList;
import java.util.List;

public class Algoritmo {

    private final DataSet dataSet;
    private final int poblacionSize;
    private final int generaciones;
    private final SeleccionRuleta seleccion;
    private final OperadoresGeneticos operadores;

    public Algoritmo(DataSet dataSet) {
        this.dataSet = dataSet;
        this.poblacionSize = 200;
        this.generaciones = 1000;
        this.seleccion = new SeleccionRuleta();
        this.operadores = new OperadoresGeneticos(0.85, 0.15, 10.0);
    }

    public Cromosoma run() {
        Poblacion poblacion = new Poblacion(poblacionSize, -500.0, 1000.0);
        poblacion.evaluarTodos(dataSet);

        System.out.println("       Algoritmo Genético      ");
        System.out.printf("%-8s %-12s %-12s %-12s%n", "Gen", "β₀", "β₁", "MSE");
        System.out.println("─".repeat(58));

        Cromosoma globalBest = poblacion.getMejor();

        for (int gen = 0; gen < generaciones; gen++) {
            List<Cromosoma> newGen = new ArrayList<>();

            // Elitismo: conservar el mejor
            newGen.add(globalBest);

            while (newGen.size() < poblacionSize) {
                Cromosoma p1 = seleccion.seleccionar(poblacion);
                Cromosoma p2 = seleccion.seleccionar(poblacion);
                Cromosoma[] children = operadores.cruce(p1, p2);
                for (Cromosoma child : children) {
                    if (newGen.size() < poblacionSize) {
                        newGen.add(operadores.mutar(child));
                    }
                }
            }

            poblacion = new Poblacion(newGen);
            poblacion.evaluarTodos(dataSet);
            Cromosoma mejor = poblacion.getMejor();
            if (mejor.getMse() < globalBest.getMse()) globalBest = mejor;

            if (gen % 50 == 0 || gen == generaciones - 1) {
                System.out.printf("%-8d %-12.4f %-12.4f %-12.6f%n",
                        gen, mejor.getBeta0(), mejor.getBeta1(), mejor.getMse());
            }
        }

        System.out.println("─".repeat(58));
        System.out.println("Mejor solución encontrada: " + globalBest+"\n");
        return globalBest;
    }
}
