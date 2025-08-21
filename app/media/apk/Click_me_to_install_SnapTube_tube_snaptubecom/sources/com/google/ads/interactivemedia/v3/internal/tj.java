package com.google.ads.interactivemedia.v3.internal;

import android.os.Looper;
import android.os.SystemClock;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
/* loaded from: classes2.dex */
public final class tj implements ts {
    public static final tm a = a(false, (long) C.TIME_UNSET);
    public static final tm b;
    public static final tm c;
    private final ExecutorService d;
    private tn<? extends to> e;
    private IOException f;

    static {
        a(true, (long) C.TIME_UNSET);
        b = new tm(2, C.TIME_UNSET, (byte) 0);
        c = new tm(3, C.TIME_UNSET, (byte) 0);
    }

    public tj(String str) {
        this.d = vf.a(str);
    }

    public static tm a(boolean z, long j) {
        return new tm(z ? 1 : 0, j, (byte) 0);
    }

    public final boolean b() {
        return this.e != null;
    }

    public final void c() {
        this.e.a(false);
    }

    public final <T extends to> long a(T t, tl<T> tlVar, int i) {
        Looper myLooper = Looper.myLooper();
        qi.c(myLooper != null);
        this.f = null;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        new tn(this, myLooper, t, tlVar, i, elapsedRealtime).a(0L);
        return elapsedRealtime;
    }

    public final void a(tp tpVar) {
        tn<? extends to> tnVar = this.e;
        if (tnVar != null) {
            tnVar.a(true);
        }
        if (tpVar != null) {
            this.d.execute(new tq(tpVar));
        }
        this.d.shutdown();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ts
    public final void a() throws IOException {
        a(Integer.MIN_VALUE);
    }

    public final void a(int i) throws IOException {
        IOException iOException = this.f;
        if (iOException == null) {
            tn<? extends to> tnVar = this.e;
            if (tnVar != null) {
                if (i == Integer.MIN_VALUE) {
                    i = tnVar.a;
                }
                tnVar.a(i);
                return;
            }
            return;
        }
        throw iOException;
    }
}
