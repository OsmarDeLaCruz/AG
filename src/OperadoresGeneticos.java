import java.util.Random;

public class OperadoresGeneticos {

    private final double frecuenciaCruce;
    private final double frecuenciaMutacion;
    private final double escalaMutacion; // amplitud máxima de mutación
    private Random random = new Random();

    public OperadoresGeneticos(double frecuenciaCruce, double frecuenciaMutacion, double escalaMutacion){
        this.frecuenciaCruce = frecuenciaCruce;
        this.frecuenciaMutacion = frecuenciaMutacion;
        this.escalaMutacion = escalaMutacion;
    }

    public Cromosoma[] cruce(Cromosoma padre1, Cromosoma padre2){
        if(random.nextDouble() > frecuenciaCruce){
            return new Cromosoma[]{ new Cromosoma(padre1.getBeta0(), padre1.getBeta1()), new Cromosoma(padre2.getBeta0(), padre2.getBeta1()) };
        }

        double alpha  = random.nextDouble();
        double c1b0   = alpha * padre1.getBeta0() + (1 - alpha) * padre2.getBeta0();
        double c1b1   = alpha * padre1.getBeta1() + (1 - alpha) * padre2.getBeta1();
        double c2b0   = (1 - alpha) * padre1.getBeta0() + alpha * padre2.getBeta0();
        double c2b1   = (1 - alpha) * padre1.getBeta1() + alpha * padre2.getBeta1();
        return new Cromosoma[]{Cromosoma.conValores(c1b0, c1b1), Cromosoma.conValores(c2b0, c2b1) };
    }

    //bit a bit
    public Cromosoma mutar(Cromosoma cromosoma){
        double b0 = cromosoma.getBeta0();
        double b1 = cromosoma.getBeta1();

        if (random.nextDouble() < frecuenciaMutacion) {
            b0 += (random.nextGaussian() * escalaMutacion);
        }
        if (random.nextDouble() < frecuenciaMutacion){
            b1 += (random.nextGaussian() * escalaMutacion);
        }
        return Cromosoma.conValores(b0, b1);
    }
}
