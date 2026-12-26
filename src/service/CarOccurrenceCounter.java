package service;

import model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public final class CarOccurrenceCounter {

    /**
     * Counts cars with the same model, power, and year as the target.
     * The model comparison is case-sensitive.
     */
    public int count(List<Car> cars, Car target) throws InterruptedException {
        Objects.requireNonNull(target, "target");
        Objects.requireNonNull(cars, "cars");

        List<Car> snapshot = List.copyOf(cars);
        if (snapshot.isEmpty()) {
            return 0;
        }

        int workerCount = Math.min(snapshot.size(),
                Math.max(2, Runtime.getRuntime().availableProcessors()));
        List<Callable<Integer>> tasks = new ArrayList<>(workerCount);
        int start = 0;
        for (int worker = 0; worker < workerCount; worker++) {
            int rangeStart = start;
            int rangeEnd = (int) ((long) (worker + 1) * snapshot.size() / workerCount);
            tasks.add(() -> countRange(snapshot, target, rangeStart, rangeEnd));
            start = rangeEnd;
        }

        ExecutorService executor = Executors.newFixedThreadPool(workerCount);
        try {
            int total = 0;
            for (Future<Integer> result : executor.invokeAll(tasks)) {
                total += result.get();
            }
            return total;
        } catch (ExecutionException exception) {
            throw new IllegalStateException("Не удалось подсчитать вхождения.", exception.getCause());
        } finally {
            executor.shutdownNow();
        }
    }

    private int countRange(List<Car> cars, Car target, int start, int end) {
        int count = 0;
        for (int index = start; index < end; index++) {
            Car car = cars.get(index);
            if (car.getModel().equals(target.getModel())
                    && Float.compare(car.getPower(), target.getPower()) == 0
                    && car.getYear() == target.getYear()) {
                count++;
            }
        }
        return count;
    }
}
