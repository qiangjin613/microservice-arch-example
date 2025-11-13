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

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * State Fixture Level 场景中的使用
 *
 * <p>主要介绍了使用Level.Invocation达到每次方法执行完成后sleep一段时间，模拟在需要唤醒线程的情况下耗时更多。
 *
 * @author <a href="mailto:qiangjin613@163.com">qiangjin</a>
 */
@BenchmarkMode(Mode.AverageTime)
public class Sample_7 {

    @State(Scope.Benchmark)
    public static class NormalState {

        ExecutorService service;

        @Setup(Level.Trial)
        public void up() {
            service = Executors.newCachedThreadPool();
        }

        @TearDown(Level.Trial)
        public void down() {
            service.shutdown();
        }
    }

    // @State 继承自 NormalState
    public static class LaggingState extends NormalState {
        public static final int SLEEP_TIME = Integer.getInteger("sleepTime", 10);

        // 每次执行测试方法时，睡眠一会儿
        @Setup(Level.Invocation)
        public void lag() throws InterruptedException {
            TimeUnit.MILLISECONDS.sleep(SLEEP_TIME);
        }
    }

    @State(Scope.Thread)
    public static class Scratch {

        private int p;

        public int doWork() {
            return p ++;
        }
    }

    public static class Task implements Callable<Integer> {

        private final Scratch scratch;

        public Task(Scratch scratch) {
            this.scratch = scratch;
        }

        @Override
        public Integer call() throws Exception {
            return scratch.doWork();
        }
    }

    @Benchmark
    public int measureHot(NormalState normalState, final Scratch scratch) throws ExecutionException, InterruptedException {
        return normalState.service.submit(new Task(scratch)).get();
    }

    @Benchmark
    public int measureCold(LaggingState laggingState, final Scratch scratch) throws ExecutionException, InterruptedException {
        return laggingState.service.submit(new Task(scratch)).get();
    }

    public static void main(String[] args) throws RunnerException {
        Options options = new OptionsBuilder()
                .include(Sample_7.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(options).run();
    }
}
