package jmh.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.TearDown;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@State(Scope.Thread)
@BenchmarkMode(Mode.Throughput)
public class Sample_5 {

    int x;

    @Setup
    public void prepare() {
        x = 1;
    }

    @TearDown
    public void check() {
        // TODO 在报告中是如何表现？
        assert x > 10 : "Nothing changed?";
    }

    @Benchmark
    public void measureRight() {
        x ++;
    }

    @Benchmark
    public void measureWrong() {
        int x = 0;
        x ++;
    }

    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include(Sample_5.class.getSimpleName())
                .threads(10)
                .forks(1)
                .jvmArgs("-ea")
                .build();
        new Runner(options).run();
    }
}
