package jmh.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.infra.Blackhole;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

import java.util.concurrent.TimeUnit;

/**
 * <b>编译器优化</b>对性能测试的影响，解决：（1）返回计算结果；（2）使用 Blackhole
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@State(Scope.Thread)
@BenchmarkMode(Mode.AverageTime)
public class Sample_8 {

    int x;

    private int compute(int d) throws InterruptedException {
        for (int c = 0; c < 10; c++) {
            d = d * d / 42;
        }
        TimeUnit.MILLISECONDS.sleep(100);
        return d;
    }

    @Benchmark
    public void baseline() {
        // do nothing, this is a baseline
    }

    @Benchmark
    public void measureWrong() throws InterruptedException {
        // 结果不被使用，整个计算被优化掉
        compute(x);
    }

    @Benchmark
    public int measureRight() throws InterruptedException {
        // 结果正在被使用，不会被编译器优化掉
        return compute(x);
    }

    // tip: 如果不想返回计算结果，也可以使用 Blackhole 显式消费，达到同样的目的。

    @Benchmark
    public void measureRight2(Blackhole bh) throws InterruptedException {
        // 结果正在被使用，不会被编译器优化掉
        bh.consume(compute(x));
    }

    @Benchmark
    public void measureRight3(Blackhole bh) throws InterruptedException {
        // 如果多个，那就多次 consume
        bh.consume(compute(x));
        bh.consume(compute(x));
    }

    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include(Sample_8.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(options).run();
    }
}
