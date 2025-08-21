package o;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
/* loaded from: classes5.dex */
public final class jr5 extends e1 {
    @Override // o.e1
    public Random a() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        cr3.e(current, "current(...)");
        return current;
    }

    @Override // kotlin.random.Random
    public double nextDouble(double d) {
        return ThreadLocalRandom.current().nextDouble(d);
    }

    @Override // kotlin.random.Random
    public int nextInt(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // kotlin.random.Random
    public long nextLong(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    @Override // kotlin.random.Random
    public long nextLong(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }
}
