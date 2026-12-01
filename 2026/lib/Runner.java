package lib;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Stream;

public final class Runner {
    public static Stream<String> iterLines(final String path) {
        try {
            return Files.lines(Path.of(path));
        } catch (IOException e) {
            e.printStackTrace();
            return Stream.of();
        }
    }

    public static <In, Out> void run(
            final String day,
            final String part,
            Supplier<In> makeInput,
            Function<In, Out> execute) {

        final long t0 = System.nanoTime();
        final In data = makeInput.get();
        final long t1 = System.nanoTime();
        final Out result = execute.apply(data);
        final long t2 = System.nanoTime();

        System.out.printf(
                "%s-%s: %s | io+parse %,d ns | solve %,d ns | total %,d ns%n",
                day, part, result, t1 - t0, t2 - t1, t2 - t0);
    }

    public static <In, Out> void runJit(
            final String day,
            final String part,
            Supplier<In> makeInput,
            Function<In, Out> execute) {

        run(day, part, makeInput, execute);
        run("[JIT] " + day, part, makeInput, execute);
    }
}
