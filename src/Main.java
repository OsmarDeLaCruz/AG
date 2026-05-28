public class Main {
    public static void main(String[] args) {
        DataSet dataSet = new DataSet();
        Algoritmo ga = new Algoritmo(dataSet);
        Cromosoma mejor = ga.run();
        LinearRegressionReport report = new LinearRegressionReport(mejor, dataSet);
        report.print();
    }
}