public class DataSet {
    private final double[] advertising;
    private final double[] sales;
    private final String xName = "advertising";
    private final String yName = "sales";

    public DataSet() {
        this.advertising = new double[]{ 23, 26, 30, 34, 43, 48, 52, 57, 58 };
        this.sales = new double[]{ 651, 762, 856, 1063, 1190, 1298, 1421, 1440, 1518 };
    }

    public double[] getAdvertising() {
        return advertising;
    }

    public double[] getSales() {
        return sales;
    }

    public String getxName() {
        return xName;
    }

    public String getyName() {
        return yName;
    }

    public int getSize(){
        return advertising.length;
    }

}