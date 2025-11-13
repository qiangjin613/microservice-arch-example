package jmh.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * @State 示例，用于多线程测试
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@BenchmarkMode(Mode.Throughput)
public class Sample_3 {

    @State(Scope.Benchmark)
    public static class BenchmarkState {
        int x;
    }

    @State(Scope.Thread)
    public static class ThreadState {
        int y;
    }

    @Benchmark
    public void measureUnshared(ThreadState state) {
        state.y ++;
    }

    @Benchmark
    public void measureShared(BenchmarkState state) {
        state.x ++;
    }


    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include(Sample_3.class.getSimpleName())
                .threads(10)
                .forks(1)
                .build();
        new Runner(options).run();
    }
}
