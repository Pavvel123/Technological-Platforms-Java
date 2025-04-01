package app.runnable;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class CompanyMedianRunnable implements Runnable {

    private List<Number> set;
    private AtomicReference<Double> returnTarget;

    public CompanyMedianRunnable(List<Number> setToAnalyze, AtomicReference<Double> returnTarget) {
        this.set = setToAnalyze;
        this.returnTarget = returnTarget;
    }

    @Override
    public void run() {
        try {
            set.sort(null);
            if (set.size() % 2 == 0) {
                returnTarget.set(
                        (set.get(set.size() / 2).doubleValue() + set.get(set.size() / 2 + 1).doubleValue()) / 2);
            } else {
                returnTarget.set(set.get(set.size() / 2).doubleValue());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
