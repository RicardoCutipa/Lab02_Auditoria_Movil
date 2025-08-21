package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.Message;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
/* loaded from: classes2.dex */
public final class op implements Handler.Callback {
    private final sf a;
    private final or b;
    private tc f;
    private long g;
    private boolean j;
    private boolean k;
    private final TreeMap<Long, Long> e = new TreeMap<>();
    private final Handler d = vf.a(vf.a(), (Handler.Callback) this);
    private final jw c = new jw();
    private long h = C.TIME_UNSET;
    private long i = C.TIME_UNSET;

    public op(tc tcVar, or orVar, sf sfVar) {
        this.f = tcVar;
        this.b = orVar;
        this.a = sfVar;
    }

    private final void c() {
        long j = this.i;
        if (j != C.TIME_UNSET && j == this.h) {
            return;
        }
        this.j = true;
        this.i = this.h;
        this.b.a();
    }

    public final void a(tc tcVar) {
        this.j = false;
        this.g = C.TIME_UNSET;
        this.f = tcVar;
        Iterator<Map.Entry<Long, Long>> it2 = this.e.entrySet().iterator();
        while (it2.hasNext()) {
            if (it2.next().getKey().longValue() < this.f.h) {
                it2.remove();
            }
        }
    }

    public final void b(ng ngVar) {
        long j = this.h;
        if (j != C.TIME_UNSET || ngVar.i > j) {
            this.h = ngVar.i;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (this.k) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        oq oqVar = (oq) message.obj;
        long j = oqVar.a;
        long j2 = oqVar.b;
        Long l = this.e.get(Long.valueOf(j2));
        if (l == null) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        } else if (l.longValue() > j) {
            this.e.put(Long.valueOf(j2), Long.valueOf(j));
        }
        return true;
    }

    public final void b() {
        this.k = true;
        this.d.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long b(ju juVar) {
        try {
            return vf.g(vf.a(juVar.e));
        } catch (ca unused) {
            return C.TIME_UNSET;
        }
    }

    public final boolean a(long j) {
        tc tcVar = this.f;
        boolean z = false;
        if (tcVar.d) {
            if (this.j) {
                return true;
            }
            Map.Entry<Long, Long> ceilingEntry = this.e.ceilingEntry(Long.valueOf(tcVar.h));
            if (ceilingEntry != null && ceilingEntry.getValue().longValue() < j) {
                long longValue = ceilingEntry.getKey().longValue();
                this.g = longValue;
                this.b.a(longValue);
                z = true;
            }
            if (z) {
                c();
            }
            return z;
        }
        return false;
    }

    public final boolean a(ng ngVar) {
        if (this.f.d) {
            if (this.j) {
                return true;
            }
            long j = this.h;
            if (j == C.TIME_UNSET || j >= ngVar.h) {
                return false;
            }
            c();
            return true;
        }
        return false;
    }

    public final os a() {
        return new os(this, new mq(this.a));
    }
}
