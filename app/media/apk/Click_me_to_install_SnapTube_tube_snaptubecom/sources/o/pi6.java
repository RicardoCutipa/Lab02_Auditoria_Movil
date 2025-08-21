package o;

import java.util.concurrent.TimeUnit;
/* loaded from: classes2.dex */
public class pi6 {
    public static final long d = TimeUnit.HOURS.toMillis(24);
    public static final long e = TimeUnit.MINUTES.toMillis(30);
    public final ej8 a = ej8.c();
    public long b;
    public int c;

    public static boolean c(int i) {
        if (i != 429 && (i < 500 || i >= 600)) {
            return false;
        }
        return true;
    }

    public static boolean d(int i) {
        if ((i < 200 || i >= 300) && i != 401 && i != 404) {
            return false;
        }
        return true;
    }

    public final synchronized long a(int i) {
        if (!c(i)) {
            return d;
        }
        return (long) Math.min(Math.pow(2.0d, this.c) + this.a.e(), e);
    }

    public synchronized boolean b() {
        boolean z;
        if (this.c != 0) {
            if (this.a.a() <= this.b) {
                z = false;
            }
        }
        z = true;
        return z;
    }

    public final synchronized void e() {
        this.c = 0;
    }

    public synchronized void f(int i) {
        if (d(i)) {
            e();
            return;
        }
        this.c++;
        this.b = this.a.a() + a(i);
    }
}
