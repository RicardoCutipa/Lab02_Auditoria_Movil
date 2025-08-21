package o;

import kotlin.random.Random;
/* loaded from: classes5.dex */
public abstract class e1 extends Random {
    public abstract java.util.Random a();

    @Override // kotlin.random.Random
    public int nextBits(int i) {
        return ob6.g(a().nextInt(), i);
    }

    @Override // kotlin.random.Random
    public boolean nextBoolean() {
        return a().nextBoolean();
    }

    @Override // kotlin.random.Random
    public byte[] nextBytes(byte[] bArr) {
        cr3.f(bArr, "array");
        a().nextBytes(bArr);
        return bArr;
    }

    @Override // kotlin.random.Random
    public double nextDouble() {
        return a().nextDouble();
    }

    @Override // kotlin.random.Random
    public float nextFloat() {
        return a().nextFloat();
    }

    @Override // kotlin.random.Random
    public int nextInt() {
        return a().nextInt();
    }

    @Override // kotlin.random.Random
    public long nextLong() {
        return a().nextLong();
    }

    @Override // kotlin.random.Random
    public int nextInt(int i) {
        return a().nextInt(i);
    }
}
