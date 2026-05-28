import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SeleccionRuleta {

    private final Random random = new Random();

    public Cromosoma seleccionar(Poblacion poblacion){
        double total  = poblacion.totalRouletteWeight();
        double spin   = random.nextDouble() * total;
        double cumulative = 0;

        for (Cromosoma c : poblacion.getCromosomas()) {
            cumulative += 1.0 / (1.0 + c.getMse());
            if (cumulative >= spin) return c;
        }
        List<Cromosoma> list = poblacion.getCromosomas();
        return list.get(list.size() - 1);
    }

    //seleccionar varios a la vez
    public List<Cromosoma> selecionarVarios(Poblacion poblacion, int count){
        List<Cromosoma> seleccionado = new ArrayList<>();
        for (int i = 0; i < count; i++){
            seleccionado.add(seleccionar(poblacion));
        }
        return seleccionado;
    }
}
