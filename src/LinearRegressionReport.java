public class LinearRegressionReport {
    private final Cromosoma mejor;
    private final DataSet dataSet;

    public LinearRegressionReport(Cromosoma mejor, DataSet dataSet) {
        this.mejor = mejor;
        this.dataSet = dataSet;
    }

    public void print() {
        String xName = dataSet.getxName();
        String yName = dataSet.getyName();
        double b0    = mejor.getBeta0();
        double b1    = mejor.getBeta1();

        // ecuación
        System.out.println("           ECUACIÓN DE REGRESIÓN LINEAL SIMPLE            ");
        System.out.printf( "  %s = %.4f + %.4f × %s%n", yName, b0, b1, xName);
        System.out.printf( "  MSE = %.6f%n", mejor.getMse());

        // experimentos
        double[] experimentos = { 35.0, 45.0, 60.0, 70.0, 80.0 };


        System.out.println("               SIMULACIÓN DE EXPERIMENTOS                  ");
        System.out.printf( "│  %-20s│  %-33s│%n", xName , " Predicted " + yName );

        for (double x : experimentos) {
            double predecir = mejor.predecir(x);
            System.out.printf("│  %-20.1f│  %-33.4f│%n", x, predecir);
        }

        // comparativa
        System.out.println("\n");
        System.out.println("           DATASET: REAL vs PREDICHO                        ");
        System.out.printf( "│  %-12s│  %-14s│  %-14s│  %-9s│%n", xName, "Real " + yName, "Pred. " + yName, "Error");

        double[] adv   = dataSet.getAdvertising();
        double[] sales = dataSet.getSales();
        for (int i = 0; i < dataSet.getSize(); i++) {
            double pred  = mejor.predecir(adv[i]);
            double error = sales[i] - pred;
            System.out.printf("│  %-12.1f│  %-14.2f│  %-14.4f│  %-9.4f│%n",
                    adv[i], sales[i], pred, error);
        }
    }
}