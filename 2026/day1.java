import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.stream.IntStream;

import lib.Runner;

class Day1 {
    public static void main() {
        // Day1-P1: 43117448 | io+parse 924,709 ns | solve 5,237,958 ns | total
        // 6,162,667 ns
        // [JIT] Day1-P1: 43117448 | io+parse 89,500 ns | solve 543,750 ns | total
        // 633,250 ns
        Runner.runJit(
                "Day1", "P1",
                () -> Runner.iterLines("./data/day1p1.txt").mapToInt(Integer::parseInt),
                Day1::solvep1);

        Runner.runJit(
                "Day1", "P2",
                () -> Runner.iterLines("./data/day1p1.txt").mapToInt(Integer::parseInt),
                Day1::solvep2);
    }

    public static Long solvep1(final IntStream in) {
        var countMap = new HashMap<Integer, Integer>();
        in.forEach(num -> {
            countMap.merge(num, 1, Integer::sum);
        });

        var cmp = Comparator.comparingLong((Map.Entry<Integer, Integer> it) -> it.getValue()).reversed();
        var pq = new PriorityQueue<Map.Entry<Integer, Integer>>(cmp);
        pq.addAll(countMap.entrySet());

        long result = 1;
        for (int i = 0; i < 3; ++i)
            result *= pq.remove().getKey();

        return result;
    }

    public static Long solvep2(final IntStream in) {
        var countMap = new HashMap<Integer, Integer>();
        in.forEach(num -> {
            countMap.merge(num, 1, Integer::sum);
        });

        var cmp = Comparator.comparingLong((Map.Entry<Integer, Integer> it) -> it.getValue());
        var pq = new PriorityQueue<Map.Entry<Integer, Integer>>(cmp);
        pq.addAll(countMap.entrySet());

        long result = 1;
        for (int i = 0; i < 3; ++i)
            result *= pq.remove().getKey();

        return result;
    }
}
