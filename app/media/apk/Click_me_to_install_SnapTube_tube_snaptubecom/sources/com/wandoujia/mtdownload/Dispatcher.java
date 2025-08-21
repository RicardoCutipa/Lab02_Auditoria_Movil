package com.wandoujia.mtdownload;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.mtdownload.a;
import com.wandoujia.mtdownload.b;
import com.wandoujia.mtdownload.c;
import com.wandoujia.mtdownload.d;
import com.wandoujia.mtdownload.impl.StopRequestException;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import o.di2;
import o.fk5;
import o.i68;
import o.lb4;
import o.p18;
import o.ru0;
/* loaded from: classes4.dex */
public class Dispatcher implements d.e, b.a, a.InterfaceC0484a {
    public final String a;
    public final String b;
    public final Context c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public List g;
    public Map h;
    public e i;
    public d j;
    public com.wandoujia.mtdownload.b k;
    public com.wandoujia.mtdownload.a l;
    public final long m;

    /* renamed from: o  reason: collision with root package name */
    public STATE f510o;
    public int q;
    public int r;
    public long s;
    public StopRequestException t;
    public lb4 v;
    public long w;
    public long y;
    public final Handler n = new c(this);
    public int p = 4;
    public final f u = new f(10000);
    public com.wandoujia.mtdownload.c x = new com.wandoujia.mtdownload.c();
    public final SharedPreferences.OnSharedPreferenceChangeListener z = new a();

    /* loaded from: classes4.dex */
    public enum STATE {
        ST_CONFIRMING_TOTAL_SIZE,
        ST_TOTAL_SIZE_CONFIRMED,
        ST_CREATING_FILE,
        ST_FILE_CREATED,
        ST_DOWNLOADING,
        ST_FINISHED,
        ST_ERROR
    }

    /* loaded from: classes4.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* renamed from: com.wandoujia.mtdownload.Dispatcher$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0483a implements Runnable {
            public final /* synthetic */ int a;

            public RunnableC0483a(int i) {
                this.a = i;
            }

            @Override // java.lang.Runnable
            public void run() {
                Dispatcher.this.p = this.a;
                Dispatcher dispatcher = Dispatcher.this;
                dispatcher.q = dispatcher.p;
                Dispatcher.this.N(0);
            }
        }

        public a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            SharedPreferences sharedPreferences2;
            if (!"download_threads_per_task".equals(str) || (sharedPreferences2 = Dispatcher.this.c.getSharedPreferences(fk5.a, 0)) == null) {
                return;
            }
            Dispatcher.this.n.post(new RunnableC0483a(Dispatcher.w(sharedPreferences2)));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[STATE.values().length];
            a = iArr;
            try {
                iArr[STATE.ST_CONFIRMING_TOTAL_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[STATE.ST_TOTAL_SIZE_CONFIRMED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[STATE.ST_FILE_CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[STATE.ST_FINISHED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[STATE.ST_ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[STATE.ST_DOWNLOADING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[STATE.ST_CREATING_FILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends Handler {
        public WeakReference a;

        public c(Dispatcher dispatcher) {
            this.a = new WeakReference(dispatcher);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            removeMessages(1);
            Dispatcher dispatcher = (Dispatcher) this.a.get();
            if (dispatcher != null && !dispatcher.f) {
                dispatcher.y();
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void m(Dispatcher dispatcher, com.wandoujia.mtdownload.c cVar);
    }

    /* loaded from: classes4.dex */
    public interface e {
        void a(Dispatcher dispatcher, StopRequestException stopRequestException);

        void b(Dispatcher dispatcher, int i);

        void e(Dispatcher dispatcher);

        void g(Dispatcher dispatcher);

        void h(Dispatcher dispatcher, long j);

        void j(Dispatcher dispatcher);

        void k(Dispatcher dispatcher);
    }

    /* loaded from: classes4.dex */
    public static class f {
        public int a;
        public long b;

        public f(int i) {
            this.a = i;
            b();
        }

        public boolean a() {
            if (this.b + this.a <= SystemClock.uptimeMillis()) {
                return true;
            }
            return false;
        }

        public void b() {
            this.b = SystemClock.uptimeMillis();
        }
    }

    public Dispatcher(Context context, String str, String str2, long j, boolean z) {
        this.c = context;
        this.a = str;
        this.b = str2;
        this.m = j;
        this.d = z;
    }

    public static boolean v(String str) {
        String scheme = Uri.parse(str).getScheme();
        if (!"http".equals(scheme) && !"https".equals(scheme)) {
            return false;
        }
        return true;
    }

    public static int w(SharedPreferences sharedPreferences) {
        return Math.min(10, Math.max(1, sharedPreferences.getInt("download_threads_per_task", 4)));
    }

    public void A(lb4 lb4Var) {
        this.v = lb4Var;
    }

    public void B(d dVar) {
        this.j = dVar;
    }

    public void C(e eVar) {
        this.i = eVar;
    }

    public void D(long j, com.wandoujia.mtdownload.c cVar) {
        if (this.e) {
            return;
        }
        this.e = true;
        SharedPreferences sharedPreferences = this.c.getSharedPreferences(fk5.a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.registerOnSharedPreferenceChangeListener(this.z);
            this.p = w(sharedPreferences);
        }
        this.q = this.p;
        this.g = new ArrayList(this.p);
        if (!v(this.a)) {
            STATE state = STATE.ST_ERROR;
            M(state, new StopRequestException(400, "Invalid url: " + this.a));
        } else if (TextUtils.isEmpty(this.b)) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalArgumentException("file path is empty: " + this.b + " url: " + this.a));
            M(STATE.ST_ERROR, new StopRequestException(499, "file path is empty"));
        } else {
            if (j > 0) {
                if (t(j, cVar)) {
                    ProductionEnv.d("MTDownload", "resume downloading: totalLength=" + j + ", downloaded=" + cVar);
                    this.w = j;
                    this.x = cVar;
                    L(STATE.ST_TOTAL_SIZE_CONFIRMED);
                    N(0);
                    return;
                }
                ProductionEnv.d("MTDownload", "can't resume since file size is not match");
                di2.s(this.b);
            }
            new File(this.b).getParentFile().mkdirs();
            F();
        }
    }

    public final void E() {
        com.wandoujia.mtdownload.a aVar = this.l;
        if (aVar != null) {
            aVar.p();
        }
        L(STATE.ST_CREATING_FILE);
        com.wandoujia.mtdownload.a aVar2 = new com.wandoujia.mtdownload.a(this.n, this.b, this.w, this, this.v);
        this.l = aVar2;
        aVar2.o();
    }

    public final void F() {
        com.wandoujia.mtdownload.b bVar = this.k;
        if (bVar != null) {
            bVar.l();
        }
        L(STATE.ST_CONFIRMING_TOTAL_SIZE);
        com.wandoujia.mtdownload.b bVar2 = new com.wandoujia.mtdownload.b(this.n, this.a, this.h, null, this);
        this.k = bVar2;
        bVar2.k();
    }

    public final void G(long j, long j2) {
        STATE state = this.f510o;
        STATE state2 = STATE.ST_DOWNLOADING;
        if (state != state2) {
            L(state2);
        }
        long j3 = this.s;
        this.s = 1 + j3;
        p18 p18Var = new p18(j3, this.n, this.a, this.b, j, j2, this.d);
        p18Var.x(this.v);
        p18Var.u(this.h);
        this.g.add(p18Var);
        p18Var.w(this);
        if (!s()) {
            p18Var.z();
        } else {
            I();
        }
    }

    public final boolean H(com.wandoujia.mtdownload.d dVar) {
        if (dVar.j()) {
            return true;
        }
        if (s() && dVar.g() > this.m) {
            return false;
        }
        dVar.z();
        return true;
    }

    public final void I() {
        int i = 0;
        for (com.wandoujia.mtdownload.d dVar : this.g) {
            if (H(dVar)) {
                i++;
            }
            int i2 = this.q;
            if (i >= i2 && i2 > 0) {
                return;
            }
        }
    }

    public void J(boolean z) {
        if (this.f) {
            return;
        }
        this.f = true;
        SharedPreferences sharedPreferences = this.c.getSharedPreferences(fk5.a, 0);
        if (sharedPreferences != null) {
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this.z);
        }
        e eVar = this.i;
        if (eVar != null) {
            eVar.j(this);
        }
        this.n.removeCallbacksAndMessages(null);
        C(null);
        B(null);
        com.wandoujia.mtdownload.b bVar = this.k;
        if (bVar != null) {
            bVar.l();
        }
        com.wandoujia.mtdownload.a aVar = this.l;
        if (aVar != null) {
            aVar.p();
        }
        for (com.wandoujia.mtdownload.d dVar : this.g) {
            dVar.A();
        }
        if (z) {
            com.wandoujia.mtdownload.b bVar2 = this.k;
            if (bVar2 != null) {
                bVar2.d();
            }
            com.wandoujia.mtdownload.a aVar2 = this.l;
            if (aVar2 != null) {
                aVar2.f();
            }
            for (com.wandoujia.mtdownload.d dVar2 : this.g) {
                dVar2.k();
            }
        }
        this.k = null;
        this.l = null;
        this.g.clear();
    }

    public final boolean K() {
        if (this.w > 0) {
            return true;
        }
        return false;
    }

    public final void L(STATE state) {
        M(state, null);
    }

    public final void M(STATE state, StopRequestException stopRequestException) {
        StopRequestException stopRequestException2;
        List list;
        if (state != STATE.ST_CONFIRMING_TOTAL_SIZE && this.f510o == state) {
            return;
        }
        this.f510o = state;
        int i = b.a[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            if (this.x.a() == 1 && this.x.d() >= this.w && ((list = this.g) == null || list.size() == 0)) {
                                L(STATE.ST_FINISHED);
                            } else {
                                e eVar = this.i;
                                if (eVar != null) {
                                    if (stopRequestException != null) {
                                        stopRequestException2 = stopRequestException;
                                    } else {
                                        stopRequestException2 = this.t;
                                    }
                                    eVar.a(this, stopRequestException2);
                                }
                                String str = this.a;
                                if (stopRequestException == null) {
                                    stopRequestException = this.t;
                                }
                                i68.a(str, stopRequestException);
                                i68.c(this.a);
                                i68.d(this.a);
                            }
                            J(false);
                            return;
                        }
                        return;
                    }
                    e eVar2 = this.i;
                    if (eVar2 != null) {
                        eVar2.g(this);
                    }
                    J(false);
                    i68.d(this.a);
                    return;
                }
                e eVar3 = this.i;
                if (eVar3 != null) {
                    eVar3.k(this);
                    return;
                }
                return;
            }
            e eVar4 = this.i;
            if (eVar4 != null) {
                eVar4.h(this, this.w);
                return;
            }
            return;
        }
        e eVar5 = this.i;
        if (eVar5 != null) {
            eVar5.e(this);
        }
    }

    public final void N(int i) {
        if (i > 0) {
            this.n.sendEmptyMessageDelayed(1, i);
        } else {
            this.n.sendEmptyMessage(1);
        }
    }

    public final void O(com.wandoujia.mtdownload.d dVar, StopRequestException stopRequestException) {
        int finalStatus = stopRequestException.getFinalStatus();
        if (finalStatus == 498) {
            this.r -= 5;
        } else if (finalStatus != 495) {
            this.r -= 10;
        } else {
            this.r--;
        }
    }

    @Override // com.wandoujia.mtdownload.a.InterfaceC0484a
    public void a(int i) {
        e eVar;
        if (this.f510o == STATE.ST_CREATING_FILE && (eVar = this.i) != null) {
            eVar.b(this, i);
        }
    }

    @Override // com.wandoujia.mtdownload.a.InterfaceC0484a
    public void b() {
        if (this.f510o == STATE.ST_CREATING_FILE) {
            L(STATE.ST_FILE_CREATED);
            N(0);
        }
    }

    @Override // com.wandoujia.mtdownload.b.a
    public void c(long j) {
        if (this.f510o == STATE.ST_CONFIRMING_TOTAL_SIZE) {
            if (j > 0) {
                this.w = j;
                L(STATE.ST_TOTAL_SIZE_CONFIRMED);
                E();
                return;
            }
            G(0L, 0L);
        }
    }

    @Override // com.wandoujia.mtdownload.b.a
    public void d(StopRequestException stopRequestException) {
        if (this.f510o == STATE.ST_CONFIRMING_TOTAL_SIZE) {
            G(0L, 0L);
        }
    }

    @Override // com.wandoujia.mtdownload.d.e
    public void e(com.wandoujia.mtdownload.d dVar, StopRequestException stopRequestException) {
        ProductionEnv.d("MTDownload", dVar + " error: [" + stopRequestException.getFinalStatus() + "] " + stopRequestException);
        this.g.remove(dVar);
        this.t = stopRequestException;
        this.u.b();
        if (this.f510o == STATE.ST_DOWNLOADING) {
            u(dVar, stopRequestException);
        }
    }

    @Override // com.wandoujia.mtdownload.d.e
    public void f(com.wandoujia.mtdownload.d dVar, long j) {
        if (j > 0 && j != this.w) {
            this.w = j;
            e eVar = this.i;
            if (eVar != null) {
                eVar.h(this, j);
            }
            N(0);
        }
    }

    @Override // com.wandoujia.mtdownload.a.InterfaceC0484a
    public void g(StopRequestException stopRequestException) {
        if (this.f510o == STATE.ST_CREATING_FILE) {
            M(STATE.ST_ERROR, stopRequestException);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003d, code lost:
        if (r2 != r0) goto L15;
     */
    @Override // com.wandoujia.mtdownload.d.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void h(com.wandoujia.mtdownload.d r8, long r9, long r11) {
        /*
            r7 = this;
            r0 = 0
            int r8 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r8 > 0) goto L7
            return
        L7:
            com.wandoujia.mtdownload.c r8 = r7.x
            long r2 = r8.d()
            com.wandoujia.mtdownload.c r8 = r7.x
            r8.l(r9, r11)
            com.wandoujia.mtdownload.Dispatcher$d r8 = r7.j
            if (r8 == 0) goto L46
            long r8 = android.os.SystemClock.elapsedRealtime()
            com.wandoujia.mtdownload.c r10 = new com.wandoujia.mtdownload.c
            com.wandoujia.mtdownload.c r11 = r7.x
            r10.<init>(r11)
            long r11 = r7.y
            long r11 = r8 - r11
            r4 = 1100(0x44c, double:5.435E-321)
            int r6 = (r11 > r4 ? 1 : (r11 == r4 ? 0 : -1))
            if (r6 >= 0) goto L3f
            long r11 = r7.w
            int r4 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r4 <= 0) goto L46
            long r11 = r10.d()
            long r0 = r7.w
            int r4 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r4 != 0) goto L46
            int r11 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r11 == 0) goto L46
        L3f:
            r7.y = r8
            com.wandoujia.mtdownload.Dispatcher$d r8 = r7.j
            r8.m(r7, r10)
        L46:
            com.wandoujia.mtdownload.Dispatcher$f r8 = r7.u
            boolean r8 = r8.a()
            if (r8 == 0) goto L61
            com.wandoujia.mtdownload.Dispatcher$f r8 = r7.u
            r8.b()
            int r8 = r7.r
            int r8 = r8 + 2
            r7.r = r8
            r9 = 10
            if (r8 < r9) goto L61
            r8 = 0
            r7.N(r8)
        L61:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.mtdownload.Dispatcher.h(com.wandoujia.mtdownload.d, long, long):void");
    }

    @Override // com.wandoujia.mtdownload.d.e
    public void i(com.wandoujia.mtdownload.d dVar) {
        this.g.remove(dVar);
        if (!K()) {
            if (this.w != this.x.d()) {
                long d2 = this.x.d();
                this.w = d2;
                e eVar = this.i;
                if (eVar != null) {
                    eVar.h(this, d2);
                }
            }
            L(STATE.ST_FINISHED);
            return;
        }
        this.r += 10;
        N(0);
    }

    public final boolean s() {
        if (this.m > 0) {
            return true;
        }
        return false;
    }

    public final boolean t(long j, com.wandoujia.mtdownload.c cVar) {
        long length = new File(this.b).length();
        if (length <= j && length >= cVar.b()) {
            return true;
        }
        return false;
    }

    public final void u(com.wandoujia.mtdownload.d dVar, StopRequestException stopRequestException) {
        if (!K()) {
            M(STATE.ST_ERROR, stopRequestException);
            return;
        }
        O(dVar, stopRequestException);
        N(200);
    }

    public final int x() {
        int i = 0;
        if (ru0.c(this.g)) {
            return 0;
        }
        if (!s()) {
            return this.g.size();
        }
        for (com.wandoujia.mtdownload.d dVar : this.g) {
            if (dVar != null && dVar.j()) {
                i++;
            }
        }
        return i;
    }

    public final void y() {
        c.a aVar;
        c.a[] i;
        if (!K()) {
            return;
        }
        if (this.x.a() == 1 && this.x.d() >= this.w) {
            List list = this.g;
            if (list == null || list.isEmpty()) {
                L(STATE.ST_FINISHED);
                return;
            }
            return;
        }
        while (true) {
            int i2 = this.r;
            if (i2 > -10) {
                break;
            }
            this.r = i2 + 10;
            this.q--;
            ProductionEnv.d("MTDownload", "schedule reduce thread, softLimit: " + this.q);
        }
        while (true) {
            int i3 = this.r;
            if (i3 < 10) {
                break;
            }
            this.r = i3 - 10;
            this.q++;
            ProductionEnv.d("MTDownload", "schedule increase thread, softLimit: " + this.q);
        }
        if (this.q <= 0 && x() <= 0) {
            ProductionEnv.d("MTDownload", "schedule no thread error");
            L(STATE.ST_ERROR);
            return;
        }
        int i4 = this.q;
        int i5 = this.p;
        if (i4 > i5) {
            this.q = i5;
        }
        if (s()) {
            I();
        }
        if (this.q <= x()) {
            return;
        }
        com.wandoujia.mtdownload.c h = new com.wandoujia.mtdownload.c(0L, this.w).h(this.x);
        for (com.wandoujia.mtdownload.d dVar : this.g) {
            h.f(dVar.i(), dVar.g());
        }
        int min = Math.min(this.q - x(), h.a());
        while (true) {
            int i6 = min - 1;
            aVar = null;
            if (min <= 0) {
                break;
            }
            c.a aVar2 = null;
            for (c.a aVar3 : h.i()) {
                if (aVar2 == null || aVar3.f() < aVar2.f()) {
                    aVar2 = aVar3;
                }
            }
            if (aVar2 == null) {
                break;
            }
            G(aVar2.g(), aVar2.f());
            h.g(aVar2);
            min = i6;
        }
        if (this.q <= x()) {
            return;
        }
        com.wandoujia.mtdownload.d dVar2 = null;
        for (com.wandoujia.mtdownload.d dVar3 : this.g) {
            c.a aVar4 = new c.a(dVar3.i() + dVar3.d(), dVar3.g() - dVar3.d());
            if (aVar == null || aVar.f() < aVar4.f()) {
                dVar2 = dVar3;
                aVar = aVar4;
            }
        }
        if (aVar != null && aVar.f() > 0) {
            long max = Math.max((aVar.f() / ((this.q - x()) + 1)) + 1, (long) PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID);
            if (s()) {
                long j = this.m;
                if (max > j) {
                    max = j;
                }
            }
            long g = aVar.g();
            while (g < aVar.e()) {
                long min2 = Math.min(g + max, aVar.e());
                if (g == aVar.g()) {
                    dVar2.y(min2);
                    H(dVar2);
                } else {
                    if (s() && this.q <= x()) {
                        min2 = aVar.e();
                    }
                    G(g, min2 - g);
                }
                g = min2;
            }
        }
    }

    public void z(Map map) {
        this.h = map;
    }
}
