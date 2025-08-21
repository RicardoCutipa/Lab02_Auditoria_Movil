package o;

import android.os.SystemClock;
/* loaded from: classes4.dex */
public final class q47 implements ha3 {
    public static final a d = new a(null);
    public int a;
    public long b = -1;
    public long c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.ha3
    public long a() {
        return this.b;
    }

    @Override // o.ha3
    public void b() {
        long j;
        this.a++;
        if (this.b != -1) {
            j = SystemClock.elapsedRealtime() - this.b;
        } else {
            j = 0;
        }
        this.c = j;
        this.b = SystemClock.elapsedRealtime();
    }

    @Override // o.ha3
    public long c() {
        return this.c;
    }

    @Override // o.ha3
    public int getCount() {
        return this.a;
    }
}
