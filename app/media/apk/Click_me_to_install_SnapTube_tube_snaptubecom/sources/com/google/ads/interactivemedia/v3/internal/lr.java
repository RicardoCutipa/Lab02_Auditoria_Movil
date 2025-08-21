package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes2.dex */
public final class lr {
    public final int a;
    public final lo b;
    private final CopyOnWriteArrayList<mb> c;
    private final long d;

    public lr() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public final lr a(int i, lo loVar, long j) {
        return new lr(this.c, 0, loVar, j);
    }

    public final void b() {
        final lo loVar = (lo) qi.a(this.b);
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, loVar) { // from class: com.google.ads.interactivemedia.v3.internal.lt
                private final lr a;
                private final lq b;
                private final lo c;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = loVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.b(lrVar.a, this.c);
                }
            });
        }
    }

    public final void c() {
        final lo loVar = (lo) qi.a(this.b);
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, loVar) { // from class: com.google.ads.interactivemedia.v3.internal.ly
                private final lr a;
                private final lq b;
                private final lo c;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = loVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.c(lrVar.a, this.c);
                }
            });
        }
    }

    private lr(CopyOnWriteArrayList<mb> copyOnWriteArrayList, int i, lo loVar, long j) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = loVar;
        this.d = j;
    }

    public final void a(Handler handler, lq lqVar) {
        qi.b((handler == null || lqVar == null) ? false : true);
        this.c.add(new mb(handler, lqVar));
    }

    public final void a(lq lqVar) {
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            if (next.b == lqVar) {
                this.c.remove(next);
            }
        }
    }

    public final void b(sr srVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
        b(srVar, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3);
    }

    public final void b(sr srVar, Uri uri, Map<String, List<String>> map, int i, int i2, bs bsVar, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
        final mc mcVar = new mc(srVar, uri, map, j3, j4, j5);
        final md mdVar = new md(i, i2, bsVar, i3, obj, a(j), a(j2));
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, mcVar, mdVar) { // from class: com.google.ads.interactivemedia.v3.internal.lw
                private final lr a;
                private final lq b;
                private final mc c;
                private final md d;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = mcVar;
                    this.d = mdVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.c(lrVar.a, lrVar.b, this.c, this.d);
                }
            });
        }
    }

    public final void a() {
        final lo loVar = (lo) qi.a(this.b);
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, loVar) { // from class: com.google.ads.interactivemedia.v3.internal.ls
                private final lr a;
                private final lq b;
                private final lo c;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = loVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.a(lrVar.a, this.c);
                }
            });
        }
    }

    public final void a(sr srVar, int i, long j) {
        a(srVar, i, -1, (bs) null, 0, (Object) null, C.TIME_UNSET, C.TIME_UNSET, j);
    }

    public final void a(sr srVar, int i, int i2, bs bsVar, int i3, Object obj, long j, long j2, long j3) {
        final mc mcVar = new mc(srVar, srVar.a, Collections.emptyMap(), j3, 0L, 0L);
        final md mdVar = new md(i, i2, bsVar, i3, obj, a(j), a(j2));
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, mcVar, mdVar) { // from class: com.google.ads.interactivemedia.v3.internal.lu
                private final lr a;
                private final lq b;
                private final mc c;
                private final md d;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = mcVar;
                    this.d = mdVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.a(lrVar.a, lrVar.b, this.c, this.d);
                }
            });
        }
    }

    public final void a(sr srVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3) {
        a(srVar, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3);
    }

    public final void a(sr srVar, Uri uri, Map<String, List<String>> map, int i, int i2, bs bsVar, int i3, Object obj, long j, long j2, long j3, long j4, long j5) {
        final mc mcVar = new mc(srVar, uri, map, j3, j4, j5);
        final md mdVar = new md(i, i2, bsVar, i3, obj, a(j), a(j2));
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, mcVar, mdVar) { // from class: com.google.ads.interactivemedia.v3.internal.lv
                private final lr a;
                private final lq b;
                private final mc c;
                private final md d;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = mcVar;
                    this.d = mdVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.b(lrVar.a, lrVar.b, this.c, this.d);
                }
            });
        }
    }

    public final void a(sr srVar, Uri uri, Map<String, List<String>> map, int i, long j, long j2, long j3, IOException iOException, boolean z) {
        a(srVar, uri, map, i, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, j, j2, j3, iOException, z);
    }

    public final void a(sr srVar, Uri uri, Map<String, List<String>> map, int i, int i2, bs bsVar, int i3, Object obj, long j, long j2, long j3, long j4, long j5, final IOException iOException, final boolean z) {
        final mc mcVar = new mc(srVar, uri, map, j3, j4, j5);
        final md mdVar = new md(i, i2, bsVar, i3, obj, a(j), a(j2));
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, mcVar, mdVar, iOException, z) { // from class: com.google.ads.interactivemedia.v3.internal.lx
                private final lr a;
                private final lq b;
                private final mc c;
                private final md d;
                private final IOException e;
                private final boolean f;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = mcVar;
                    this.d = mdVar;
                    this.e = iOException;
                    this.f = z;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.a(lrVar.a, lrVar.b, this.c, this.d, this.e, this.f);
                }
            });
        }
    }

    public final void a(int i, long j, long j2) {
        final md mdVar = new md(1, i, null, 3, null, a(j), a(j2));
        final lo loVar = (lo) qi.a(this.b);
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, loVar, mdVar) { // from class: com.google.ads.interactivemedia.v3.internal.lz
                private final lr a;
                private final lq b;
                private final lo c;
                private final md d;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = loVar;
                    this.d = mdVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.a(lrVar.a, this.c, this.d);
                }
            });
        }
    }

    public final void a(int i, bs bsVar, int i2, Object obj, long j) {
        final md mdVar = new md(1, i, bsVar, i2, obj, a(j), C.TIME_UNSET);
        Iterator<mb> it2 = this.c.iterator();
        while (it2.hasNext()) {
            mb next = it2.next();
            final lq lqVar = next.b;
            a(next.a, new Runnable(this, lqVar, mdVar) { // from class: com.google.ads.interactivemedia.v3.internal.ma
                private final lr a;
                private final lq b;
                private final md c;

                {
                    this.a = this;
                    this.b = lqVar;
                    this.c = mdVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    lr lrVar = this.a;
                    this.b.b(lrVar.a, lrVar.b, this.c);
                }
            });
        }
    }

    private final long a(long j) {
        long a = at.a(j);
        return a == C.TIME_UNSET ? C.TIME_UNSET : this.d + a;
    }

    private static void a(Handler handler, Runnable runnable) {
        if (handler.getLooper() == Looper.myLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }
}
