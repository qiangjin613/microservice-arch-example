package jmh.sample;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * JMH 测试
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
public class Sample_1 {

    @Benchmark
    public void wellHello() {}

    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include(Sample_1.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(options).run();
    }
}
