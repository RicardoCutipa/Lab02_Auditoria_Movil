package com.wandoujia.base.utils;

import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseIntArray;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import com.snaptube.util.ProductionEnv;
import java.util.HashSet;
import java.util.Set;
import o.fr7;
import o.pu2;
import o.q18;
import o.w3;
import o.w37;
import o.yh;
import rx.c;
import rx.exceptions.MissingBackpressureException;
import rx.subjects.PublishSubject;
/* loaded from: classes4.dex */
public final class RxBus {
    public static final RxBus e = new RxBus();
    public static final e f = new e(yh.c());
    public static final e g = new e(q18.b);
    public static final w3 h = new a();
    public static final w3 i = new b();
    public final fr7 a = new w37(PublishSubject.W0());
    public final Set b = new HashSet();
    public SparseIntArray c;
    public volatile int d;

    /* loaded from: classes4.dex */
    public static class EventRecordException extends RuntimeException {
        public EventRecordException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(d dVar) {
            if (ProductionEnv.isLoggable()) {
                ProductionEnv.d("RxBus", "send, event=" + dVar.toString());
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(d dVar) {
            if (ProductionEnv.isLoggable()) {
                long uptimeMillis = SystemClock.uptimeMillis() - dVar.f;
                ProductionEnv.d("RxBus", "receive, event=" + dVar.toString() + ", delay=" + uptimeMillis);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements pu2 {
        public final /* synthetic */ int[] a;

        public c(int[] iArr) {
            this.a = iArr;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(d dVar) {
            for (int i : this.a) {
                if (dVar.a == i) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        }
    }

    /* loaded from: classes4.dex */
    public static class d {
        public int a;
        public int b;
        public int c;
        public Object d;
        public Object e;
        public final long f;

        public d(int i) {
            this(i, 0, 0, null, null);
        }

        public String toString() {
            return "Event{what=" + this.a + ", arg1=" + this.b + ", arg2=" + this.c + ", obj1=" + this.d + ", obj2=" + this.e + ", ctime=" + this.f + '}';
        }

        public d(int i, int i2) {
            this(i, i2, 0, null, null);
        }

        public d(int i, int i2, int i3) {
            this(i, i2, i3, null, null);
        }

        public d(int i, Object obj) {
            this(i, 0, 0, obj, null);
        }

        public d(int i, Object obj, int i2, int i3) {
            this(i, i2, i3, obj, null);
        }

        public d(int i, Object obj, Object obj2) {
            this(i, 0, 0, obj, obj2);
        }

        public d(int i, int i2, int i3, Object obj) {
            this(i, i2, i3, obj, null);
        }

        public d(int i, int i2, Object obj, Object obj2) {
            this(i, i2, 0, obj, obj2);
        }

        public d(int i, int i2, int i3, Object obj, Object obj2) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = obj;
            this.e = obj2;
            this.f = SystemClock.uptimeMillis();
        }
    }

    /* loaded from: classes4.dex */
    public static class e implements c.InterfaceC0596c {
        public final rx.d a;

        /* loaded from: classes4.dex */
        public class a implements w3 {
            public a() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(d dVar) {
                long uptimeMillis = SystemClock.uptimeMillis() - dVar.f;
                if ((Looper.myLooper() == Looper.getMainLooper() && uptimeMillis > 1000) || (Looper.myLooper() != Looper.getMainLooper() && uptimeMillis > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS)) {
                    ProductionEnv.errorLog("RxBus", "message delayed: delay=" + uptimeMillis + ", ev=" + dVar + ", thread=" + Thread.currentThread().getName());
                }
            }
        }

        public e(rx.d dVar) {
            this.a = dVar;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(rx.c cVar) {
            if (!ProductionEnv.isLoggable()) {
                return cVar.W(this.a);
            }
            return cVar.W(this.a).w(new a()).w(RxBus.i);
        }
    }

    public static RxBus d() {
        return e;
    }

    public final synchronized void b(d dVar) {
        try {
            if (this.c == null) {
                this.c = new SparseIntArray();
            }
            int i2 = dVar.a;
            SparseIntArray sparseIntArray = this.c;
            sparseIntArray.put(i2, sparseIntArray.get(i2) + 1);
            int i3 = this.d;
            this.d = i3 + 1;
            if (i3 % 10 == 0) {
                ProductionEnv.d("RxBus", "RxBus events");
                int size = this.c.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ProductionEnv.d("RxBus", "  key=" + this.c.keyAt(i4) + ", count=" + this.c.valueAt(i4));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public rx.c c(int... iArr) {
        return this.a.w(h).C(new c(iArr)).w(i);
    }

    public void e() {
        synchronized (this.b) {
            this.b.clear();
        }
    }

    public void f(int i2) {
        i(new d(i2));
    }

    public void g(int i2, Object obj) {
        i(new d(i2, obj));
    }

    public void h(int i2, Object obj, Object obj2) {
        i(new d(i2, obj, obj2));
    }

    public void i(d dVar) {
        try {
            this.a.onNext(dVar);
            if (ProductionEnv.isLoggable()) {
                b(dVar);
            }
        } catch (Throwable th) {
            if (th instanceof MissingBackpressureException) {
                throw new EventRecordException("sendEvent: " + dVar.a, th);
            }
            throw th;
        }
    }
}
