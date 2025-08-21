package r1;

import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;
@ThreadSafe
/* loaded from: classes.dex */
public final class a {

    /* renamed from: k  reason: collision with root package name */
    public static ScheduledExecutorService f4256k;

    /* renamed from: a  reason: collision with root package name */
    public final a f4257a;

    /* renamed from: b  reason: collision with root package name */
    public final PowerManager.WakeLock f4258b;

    /* renamed from: c  reason: collision with root package name */
    public WorkSource f4259c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4260d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final Context f4261f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f4262g;

    /* renamed from: h  reason: collision with root package name */
    public final HashMap f4263h;

    /* renamed from: i  reason: collision with root package name */
    public int f4264i;

    /* renamed from: j  reason: collision with root package name */
    public AtomicInteger f4265j;

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public a(android.content.Context r9) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.a.<init>(android.content.Context):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
        if (r3 == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        if (r15.f4264i == 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
        c1.a.n(r15.f4261f, d1.c.a(r15.f4258b, null), 7, r15.e, null, r15.f4260d, c(), r16);
        r15.f4264i++;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(long r16) {
        /*
            r15 = this;
            r1 = r15
            r11 = r16
            java.util.concurrent.atomic.AtomicInteger r0 = r1.f4265j
            r0.incrementAndGet()
            boolean r0 = r1.f4262g
            r2 = 0
            if (r0 == 0) goto L10
            android.text.TextUtils.isEmpty(r2)
        L10:
            r1.a r13 = r1.f4257a
            monitor-enter(r13)
            java.util.HashMap r0 = r1.f4263h     // Catch: java.lang.Throwable -> L9b
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L9b
            r3 = 0
            if (r0 == 0) goto L20
            int r0 = r1.f4264i     // Catch: java.lang.Throwable -> L9b
            if (r0 <= 0) goto L2f
        L20:
            android.os.PowerManager$WakeLock r0 = r1.f4258b     // Catch: java.lang.Throwable -> L9b
            boolean r0 = r0.isHeld()     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L2f
            java.util.HashMap r0 = r1.f4263h     // Catch: java.lang.Throwable -> L9b
            r0.clear()     // Catch: java.lang.Throwable -> L9b
            r1.f4264i = r3     // Catch: java.lang.Throwable -> L9b
        L2f:
            boolean r0 = r1.f4262g     // Catch: java.lang.Throwable -> L9b
            r14 = 1
            if (r0 == 0) goto L5c
            java.util.HashMap r0 = r1.f4263h     // Catch: java.lang.Throwable -> L9b
            java.lang.Object r0 = r0.get(r2)     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer[] r0 = (java.lang.Integer[]) r0     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L4d
            java.util.HashMap r0 = r1.f4263h     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer[] r4 = new java.lang.Integer[r14]     // Catch: java.lang.Throwable -> L9b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r14)     // Catch: java.lang.Throwable -> L9b
            r4[r3] = r5     // Catch: java.lang.Throwable -> L9b
            r0.put(r2, r4)     // Catch: java.lang.Throwable -> L9b
            r3 = 1
            goto L5a
        L4d:
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L9b
            int r4 = r4.intValue()     // Catch: java.lang.Throwable -> L9b
            int r4 = r4 + r14
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)     // Catch: java.lang.Throwable -> L9b
            r0[r3] = r4     // Catch: java.lang.Throwable -> L9b
        L5a:
            if (r3 != 0) goto L64
        L5c:
            boolean r0 = r1.f4262g     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L81
            int r0 = r1.f4264i     // Catch: java.lang.Throwable -> L9b
            if (r0 != 0) goto L81
        L64:
            android.content.Context r0 = r1.f4261f     // Catch: java.lang.Throwable -> L9b
            android.os.PowerManager$WakeLock r3 = r1.f4258b     // Catch: java.lang.Throwable -> L9b
            java.lang.String r3 = d1.c.a(r3, r2)     // Catch: java.lang.Throwable -> L9b
            r4 = 7
            java.lang.String r5 = r1.e     // Catch: java.lang.Throwable -> L9b
            int r7 = r1.f4260d     // Catch: java.lang.Throwable -> L9b
            java.util.List r8 = r15.c()     // Catch: java.lang.Throwable -> L9b
            r6 = 0
            r2 = r0
            r9 = r16
            c1.a.n(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L9b
            int r0 = r1.f4264i     // Catch: java.lang.Throwable -> L9b
            int r0 = r0 + r14
            r1.f4264i = r0     // Catch: java.lang.Throwable -> L9b
        L81:
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9b
            android.os.PowerManager$WakeLock r0 = r1.f4258b
            r0.acquire()
            r2 = 0
            int r0 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r0 <= 0) goto L9a
            java.util.concurrent.ScheduledExecutorService r0 = r1.a.f4256k
            z0.j r2 = new z0.j
            r3 = 3
            r2.<init>(r3, r15)
            java.util.concurrent.TimeUnit r3 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r2, r11, r3)
        L9a:
            return
        L9b:
            r0 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> L9b
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.a.a(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003d, code lost:
        if (r4 == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0045, code lost:
        if (r13.f4264i == 1) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0047, code lost:
        c1.a.n(r13.f4261f, d1.c.a(r13.f4258b, null), 8, r13.e, null, r13.f4260d, c(), 0);
        r13.f4264i--;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r13.f4265j
            r0.decrementAndGet()
            boolean r0 = r13.f4262g
            r1 = 0
            if (r0 == 0) goto Ld
            android.text.TextUtils.isEmpty(r1)
        Ld:
            r1.a r0 = r13.f4257a
            monitor-enter(r0)
            boolean r2 = r13.f4262g     // Catch: java.lang.Throwable -> L69
            r3 = 1
            if (r2 == 0) goto L3f
            java.util.HashMap r2 = r13.f4263h     // Catch: java.lang.Throwable -> L69
            java.lang.Object r2 = r2.get(r1)     // Catch: java.lang.Throwable -> L69
            java.lang.Integer[] r2 = (java.lang.Integer[]) r2     // Catch: java.lang.Throwable -> L69
            r4 = 0
            if (r2 != 0) goto L21
            goto L3d
        L21:
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L69
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L69
            if (r5 != r3) goto L30
            java.util.HashMap r2 = r13.f4263h     // Catch: java.lang.Throwable -> L69
            r2.remove(r1)     // Catch: java.lang.Throwable -> L69
            r4 = 1
            goto L3d
        L30:
            r5 = r2[r4]     // Catch: java.lang.Throwable -> L69
            int r5 = r5.intValue()     // Catch: java.lang.Throwable -> L69
            int r5 = r5 - r3
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch: java.lang.Throwable -> L69
            r2[r4] = r5     // Catch: java.lang.Throwable -> L69
        L3d:
            if (r4 != 0) goto L47
        L3f:
            boolean r2 = r13.f4262g     // Catch: java.lang.Throwable -> L69
            if (r2 != 0) goto L64
            int r2 = r13.f4264i     // Catch: java.lang.Throwable -> L69
            if (r2 != r3) goto L64
        L47:
            android.content.Context r4 = r13.f4261f     // Catch: java.lang.Throwable -> L69
            android.os.PowerManager$WakeLock r2 = r13.f4258b     // Catch: java.lang.Throwable -> L69
            java.lang.String r5 = d1.c.a(r2, r1)     // Catch: java.lang.Throwable -> L69
            r6 = 8
            java.lang.String r7 = r13.e     // Catch: java.lang.Throwable -> L69
            int r9 = r13.f4260d     // Catch: java.lang.Throwable -> L69
            java.util.List r10 = r13.c()     // Catch: java.lang.Throwable -> L69
            r11 = 0
            r8 = 0
            c1.a.n(r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L69
            int r1 = r13.f4264i     // Catch: java.lang.Throwable -> L69
            int r1 = r1 - r3
            r13.f4264i = r1     // Catch: java.lang.Throwable -> L69
        L64:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L69
            r13.d()
            return
        L69:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L69
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.a.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0053 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> c() {
        /*
            r10 = this;
            android.os.WorkSource r0 = r10.f4259c
            java.lang.String r1 = "Unable to assign blame through WorkSource"
            java.lang.String r2 = "WorkSourceUtil"
            r3 = 0
            if (r0 != 0) goto Lc
            java.lang.reflect.Method r4 = e1.i.f1186a
            goto L21
        Lc:
            java.lang.reflect.Method r4 = e1.i.f1188c
            if (r4 == 0) goto L21
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L1d
            java.lang.Object r4 = r4.invoke(r0, r5)     // Catch: java.lang.Exception -> L1d
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: java.lang.Exception -> L1d
            int r4 = r4.intValue()     // Catch: java.lang.Exception -> L1d
            goto L22
        L1d:
            r4 = move-exception
            android.util.Log.wtf(r2, r1, r4)
        L21:
            r4 = 0
        L22:
            if (r4 != 0) goto L29
            java.util.List r0 = java.util.Collections.emptyList()
            goto L57
        L29:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6 = 0
        L2f:
            if (r6 >= r4) goto L56
            java.lang.reflect.Method r7 = e1.i.f1189d
            if (r7 == 0) goto L49
            r8 = 1
            java.lang.Object[] r8 = new java.lang.Object[r8]     // Catch: java.lang.Exception -> L45
            java.lang.Integer r9 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L45
            r8[r3] = r9     // Catch: java.lang.Exception -> L45
            java.lang.Object r7 = r7.invoke(r0, r8)     // Catch: java.lang.Exception -> L45
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L45
            goto L4a
        L45:
            r7 = move-exception
            android.util.Log.wtf(r2, r1, r7)
        L49:
            r7 = 0
        L4a:
            boolean r8 = e1.g.a(r7)
            if (r8 != 0) goto L53
            r5.add(r7)
        L53:
            int r6 = r6 + 1
            goto L2f
        L56:
            r0 = r5
        L57:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: r1.a.c():java.util.List");
    }

    public final void d() {
        if (this.f4258b.isHeld()) {
            try {
                this.f4258b.release();
            } catch (RuntimeException e) {
                if (!e.getClass().equals(RuntimeException.class)) {
                    throw e;
                }
            }
            this.f4258b.isHeld();
        }
    }
}
