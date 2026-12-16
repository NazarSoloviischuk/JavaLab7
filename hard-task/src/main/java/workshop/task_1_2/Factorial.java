package workshop.task_1_2;

import java.util.stream.LongStream;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class Factorial {

    // Варіант 2: LongStream.rangeClosed + reduce
    public static long factorial(long i) {
        return LongStream.rangeClosed(1, i)
                .reduce(1, (a, b) -> a * b);
    }

    // Варіант 1: LongStream.iterate + limit + reduce
    public static long factorialIterate(long i) {
        return LongStream.iterate(1, n -> n + 1)
                .limit(i)
                .reduce(1, (a, b) -> a * b);
    }
}