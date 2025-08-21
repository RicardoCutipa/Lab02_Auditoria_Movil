package o2;

import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import m2.j;
import n1.q2;
/* compiled from: RequestLimiter.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: d  reason: collision with root package name */
    public static final long f3304d = TimeUnit.HOURS.toMillis(24);
    public static final long e = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: a  reason: collision with root package name */
    public final j f3305a;

    /* renamed from: b  reason: collision with root package name */
    public long f3306b;

    /* renamed from: c  reason: collision with root package name */
    public int f3307c;

    public e() {
        if (q2.f3004c == null) {
            Pattern pattern = j.f2498c;
            q2.f3004c = new q2(0);
        }
        q2 q2Var = q2.f3004c;
        if (j.f2499d == null) {
            j.f2499d = new j(q2Var);
        }
        this.f3305a = j.f2499d;
    }

    public final synchronized void a(int i6) {
        boolean z5;
        long min;
        boolean z6 = false;
        if ((i6 < 200 || i6 >= 300) && i6 != 401 && i6 != 404) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            synchronized (this) {
                this.f3307c = 0;
            }
            return;
        }
        this.f3307c++;
        synchronized (this) {
            if (i6 == 429 || (i6 >= 500 && i6 < 600)) {
                z6 = true;
            }
            if (!z6) {
                min = f3304d;
            } else {
                double pow = Math.pow(2.0d, this.f3307c);
                this.f3305a.getClass();
                min = (long) Math.min(pow + ((long) (Math.random() * 1000.0d)), e);
            }
            this.f3305a.f2500a.getClass();
            this.f3306b = System.currentTimeMillis() + min;
        }
    }
}
