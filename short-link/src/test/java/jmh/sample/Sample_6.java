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
 * 测试 Fixture Level 简单示例
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@State(Scope.Thread)
@BenchmarkMode(Mode.Throughput)
public class Sample_6 {

    int x;

    @TearDown(Level.Invocation)
    public void check() {
        assert x > 1 : "Nothing changed?";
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
                .include(Sample_6.class.getSimpleName())
                .forks(1)
                .jvmArgs("-ea") // 启用断言，即 Enable Assertions。默认是 -da，即 Disable Assertions
                .shouldFailOnError(false) // switch to "true" to fail the complete run
                .build();
        new Runner(options).run();
    }
}
