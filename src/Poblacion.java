import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Poblacion {

    private List<Cromosoma> cromosomas;

    public Poblacion(int size, double minVal, double maxVal){
        cromosomas = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            cromosomas.add(Cromosoma.aleatorio(minVal, maxVal));
        }
    }

    //generación nueva
    public Poblacion(List<Cromosoma> cromosomas){
        this.cromosomas = new ArrayList<>(cromosomas);
    }

    public void evaluarTodos(DataSet ds){
        for (Cromosoma c : cromosomas) c.evaluar(ds);
    }

    public Cromosoma getMejor(){
        return Collections.min(cromosomas); // menor MSE
    }

    public double totalRouletteWeight() {
        return cromosomas.stream().mapToDouble(c -> 1.0 / (1.0 + c.getMse())).sum();
    }

    public List<Cromosoma> getCromosomas() {
        return cromosomas;
    }

    public int getSize() {
        return cromosomas.size();
    }
}
