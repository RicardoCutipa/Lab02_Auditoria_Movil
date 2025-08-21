package o;

import java.util.concurrent.TimeUnit;
import o.vb6;
/* loaded from: classes2.dex */
public abstract class oe7 extends vb6 {
    public double c;
    public double d;
    public double e;
    public long f;

    /* loaded from: classes2.dex */
    public static final class b extends oe7 {
        public final double g;

        public b(vb6.a aVar, double d) {
            super(aVar);
            this.g = d;
        }

        @Override // o.oe7
        public double m() {
            return this.e;
        }

        @Override // o.oe7
        public void n(double d, double d2) {
            double d3 = this.d;
            double d4 = this.g * d;
            this.d = d4;
            if (d3 == Double.POSITIVE_INFINITY) {
                this.c = d4;
                return;
            }
            double d5 = 0.0d;
            if (d3 != 0.0d) {
                d5 = (this.c * d4) / d3;
            }
            this.c = d5;
        }

        @Override // o.oe7
        public long p(double d, double d2) {
            return 0L;
        }
    }

    @Override // o.vb6
    public final double e() {
        return TimeUnit.SECONDS.toMicros(1L) / this.e;
    }

    @Override // o.vb6
    public final void f(double d, long j) {
        o(j);
        double micros = TimeUnit.SECONDS.toMicros(1L) / d;
        this.e = micros;
        n(d, micros);
    }

    @Override // o.vb6
    public final long k(int i, long j) {
        o(j);
        long j2 = this.f;
        double d = i;
        double min = Math.min(d, this.c);
        this.f = bc4.a(this.f, p(this.c, min) + ((long) ((d - min) * this.e)));
        this.c -= min;
        return j2;
    }

    public abstract double m();

    public abstract void n(double d, double d2);

    public void o(long j) {
        long j2 = this.f;
        if (j > j2) {
            this.c = Math.min(this.d, this.c + ((j - j2) / m()));
            this.f = j;
        }
    }

    public abstract long p(double d, double d2);

    public oe7(vb6.a aVar) {
        super(aVar);
        this.f = 0L;
    }
}
