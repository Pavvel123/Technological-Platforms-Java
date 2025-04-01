package app.runnable;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

public class CompanyMeanRunnable implements Runnable {

    private List<Number> set;
    private AtomicReference<Double> returnTarget;

    public CompanyMeanRunnable(List<Number> setToAnalyze, AtomicReference<Double> returnTarget) {
        this.set = setToAnalyze;
        this.returnTarget = returnTarget;
    }

    @Override
    public void run() {
        try {
            set.forEach(value -> {
                returnTarget.getAndSet(returnTarget.get() + value.doubleValue());
            });
            returnTarget.getAndSet(returnTarget.get() / set.size());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
