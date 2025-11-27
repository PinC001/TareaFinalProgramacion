package parsonschapter8Ej89;

public interface IAverage {
    
    private double calculateMean(double[] data) {
        if (data == null || data.length == 0) {
            return 0.0;
        }

        double sum = 0;
        for (double value : data) {
            sum += value;
        }
        return sum / data.length;
    }
    default double getMean(double[] data) {
        return calculateMean(data);
    }
}
