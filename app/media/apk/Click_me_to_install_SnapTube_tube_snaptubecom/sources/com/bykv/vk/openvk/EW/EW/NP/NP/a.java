package com.bykv.vk.openvk.EW.EW.NP.NP;

import com.bykv.vk.openvk.EW.EW.NP.NP.e;
import com.bykv.vk.openvk.EW.EW.NP.NP.lc.EW;
import com.bykv.vk.openvk.EW.EW.NP.NP.seu;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.foundation.download.Command;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import o.a02;
import o.c02;
import o.si9;
import o.tj9;
import o.uj9;
import o.xz1;
import o.zi9;
import o.zz4;
/* loaded from: classes.dex */
public abstract class a implements Runnable {
    public static final AtomicLong n = new AtomicLong();
    public volatile xz1 a;
    public final si9 b;
    public volatile List e;
    public volatile String f;
    public volatile String g;
    public volatile seu h;
    public volatile e i;
    public final AtomicInteger c = new AtomicInteger();
    public final AtomicLong d = new AtomicLong();
    public volatile boolean j = false;
    public final long k = n.incrementAndGet();
    public final AtomicInteger l = new AtomicInteger(0);
    public int m = -1;

    /* renamed from: com.bykv.vk.openvk.EW.EW.NP.NP.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class RunnableC0074a implements Runnable {
        public RunnableC0074a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.getClass();
        }
    }

    public a(xz1 xz1Var, si9 si9Var) {
        this.a = xz1Var;
        this.b = si9Var;
    }

    public a02 a(e.a aVar, int i, int i2, String str) {
        boolean z;
        zz4 b = zi9.a().b();
        uj9 uj9Var = new uj9();
        HashMap hashMap = new HashMap();
        uj9Var.b = aVar.a;
        uj9Var.a = 0;
        if (FirebasePerformance.HttpMethod.HEAD.equalsIgnoreCase(str)) {
            uj9Var.a = 4;
        }
        List<seu.b> list = this.e;
        if (list != null && !list.isEmpty()) {
            for (seu.b bVar : list) {
                if (!Command.HTTP_HEADER_RANGE.equalsIgnoreCase(bVar.a) && !"Connection".equalsIgnoreCase(bVar.a) && !"Proxy-Connection".equalsIgnoreCase(bVar.a) && !"Host".equalsIgnoreCase(bVar.a)) {
                    hashMap.put(bVar.a, bVar.b);
                }
            }
        }
        String d = c02.d(i, i2);
        if (d != null) {
            hashMap.put(Command.HTTP_HEADER_RANGE, d);
        }
        if (tj9.g) {
            hashMap.put("Cache-Control", "no-cache");
        }
        Zd o2 = Zd.o();
        c c = c.c();
        if (this.h == null) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            o2.c();
        } else {
            c.k();
        }
        if (z) {
            o2.m();
        } else {
            c.r();
        }
        uj9Var.e = hashMap;
        if (this.j) {
            this.j = false;
            return null;
        }
        return b.a(uj9Var);
    }

    public void b() {
        this.l.compareAndSet(0, 1);
    }

    public void c(int i, int i2) {
        if (i > 0 && i2 >= 0) {
            int i3 = tj9.h;
            int f = f();
            if (i3 == 1 || (i3 == 2 && f == 1)) {
                int i4 = (int) ((i2 / i) * 100.0f);
                if (i4 > 100) {
                    i4 = 100;
                }
                synchronized (this) {
                    try {
                        if (i4 <= this.m) {
                            return;
                        }
                        this.m = i4;
                        c02.o(new RunnableC0074a());
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
    }

    public boolean d() {
        if (this.l.get() == 1) {
            return true;
        }
        return false;
    }

    public boolean e() {
        if (this.l.get() == 2) {
            return true;
        }
        return false;
    }

    public int f() {
        if (this.h != null) {
            return this.h.c.a;
        }
        return 0;
    }

    public void g() {
        this.l.compareAndSet(0, 2);
    }

    public void h() {
        if (!d()) {
            return;
        }
        throw new EW();
    }

    public boolean i() {
        if (f() == 1) {
            return true;
        }
        return false;
    }
}
