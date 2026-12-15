package coffee.OOPS.encap.CompleteExample;

import java.util.concurrent.atomic.AtomicInteger;

public class EmployeeCounter {

    private final AtomicInteger count = new AtomicInteger(0);

    public void increment() {
        count.incrementAndGet();
    }

    public int getCount() {
        return count.get();
    }
}