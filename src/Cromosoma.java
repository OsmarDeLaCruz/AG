public class Cromosoma implements Comparable<Cromosoma> {
    private double beta0;
    private double beta1;
    private double mse; //error

    public Cromosoma(double beta0, double beta1){
        this.beta0 = beta0;
        this.beta1 = beta1;
        this.mse   = Double.MAX_VALUE;
    }

    // poblacion inicial
    public static Cromosoma aleatorio(double minVal, double maxVal){
        double b0 = minVal + Math.random() * (maxVal - minVal);
        double b1 = minVal + Math.random() * (maxVal - minVal);
        return new Cromosoma(b0, b1);
    }

    //hijos
    public static Cromosoma conValores(double beta0, double beta1) {
        return new Cromosoma(beta0, beta1);
    }

    public void evaluar(DataSet ds){
        double sum = 0;
        for (int i = 0; i < ds.getSize(); i++) {
            double prediccion = beta0 + beta1 * ds.getAdvertising()[i];
            double error = ds.getSales()[i] - prediccion;
            sum += error * error;
        }
        this.mse = sum / ds.getSize();
    }

    public double predecir(double x) {
        return beta0 + beta1 * x;
    }

    @Override
    public int compareTo(Cromosoma o) {
        return Double.compare(this.mse, o.mse);
    }

    public double getBeta0() {
        return beta0;
    }

    public double getBeta1() {
        return beta1;
    }

    public double getMse() {
        return mse;
    }

    @Override
    public String toString(){
        return String.format("β₀=%.4f  β₁=%.4f  MSE=%.6f", beta0, beta1, mse);    }
}
