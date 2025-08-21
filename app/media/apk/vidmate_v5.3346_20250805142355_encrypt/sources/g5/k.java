package g5;

import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;
import javax.annotation.Nullable;
/* compiled from: Dispatcher.java */
/* loaded from: classes.dex */
public final class k {
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    public ThreadPoolExecutor f1649c;

    /* renamed from: a  reason: collision with root package name */
    public int f1647a = 64;

    /* renamed from: b  reason: collision with root package name */
    public int f1648b = 5;

    /* renamed from: d  reason: collision with root package name */
    public final ArrayDeque f1650d = new ArrayDeque();
    public final ArrayDeque e = new ArrayDeque();

    /* renamed from: f  reason: collision with root package name */
    public final ArrayDeque f1651f = new ArrayDeque();

    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.util.ArrayDeque r14, java.lang.Object r15) {
        /*
            r13 = this;
            monitor-enter(r13)
            boolean r14 = r14.remove(r15)     // Catch: java.lang.Throwable -> Lbc
            if (r14 == 0) goto Lb4
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lbc
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            monitor-enter(r13)
            java.util.ArrayDeque r15 = r13.f1650d     // Catch: java.lang.Throwable -> Lb1
            java.util.Iterator r15 = r15.iterator()     // Catch: java.lang.Throwable -> Lb1
        L14:
            boolean r0 = r15.hasNext()     // Catch: java.lang.Throwable -> Lb1
            r1 = 0
            if (r0 == 0) goto L53
            java.lang.Object r0 = r15.next()     // Catch: java.lang.Throwable -> Lb1
            g5.w$b r0 = (g5.w.b) r0     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayDeque r2 = r13.e     // Catch: java.lang.Throwable -> Lb1
            int r2 = r2.size()     // Catch: java.lang.Throwable -> Lb1
            int r3 = r13.f1647a     // Catch: java.lang.Throwable -> Lb1
            if (r2 < r3) goto L2c
            goto L53
        L2c:
            java.util.ArrayDeque r2 = r13.e     // Catch: java.lang.Throwable -> Lb1
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> Lb1
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> Lb1
            if (r3 != 0) goto L49
            int r1 = r13.f1648b     // Catch: java.lang.Throwable -> Lb1
            if (r1 > 0) goto L3d
            goto L14
        L3d:
            r15.remove()     // Catch: java.lang.Throwable -> Lb1
            r14.add(r0)     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayDeque r1 = r13.e     // Catch: java.lang.Throwable -> Lb1
            r1.add(r0)     // Catch: java.lang.Throwable -> Lb1
            goto L14
        L49:
            java.lang.Object r14 = r2.next()     // Catch: java.lang.Throwable -> Lb1
            g5.w$b r14 = (g5.w.b) r14     // Catch: java.lang.Throwable -> Lb1
            r14.getClass()     // Catch: java.lang.Throwable -> Lb1
            throw r1     // Catch: java.lang.Throwable -> Lb1
        L53:
            monitor-enter(r13)     // Catch: java.lang.Throwable -> Lb1
            java.util.ArrayDeque r15 = r13.e     // Catch: java.lang.Throwable -> Lae
            r15.size()     // Catch: java.lang.Throwable -> Lae
            java.util.ArrayDeque r15 = r13.f1651f     // Catch: java.lang.Throwable -> Lae
            r15.size()     // Catch: java.lang.Throwable -> Lae
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb1
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb1
            int r15 = r14.size()
            r0 = 0
            r2 = 0
        L66:
            if (r2 >= r15) goto Lad
            java.lang.Object r3 = r14.get(r2)
            g5.w$b r3 = (g5.w.b) r3
            monitor-enter(r13)
            java.util.concurrent.ThreadPoolExecutor r4 = r13.f1649c     // Catch: java.lang.Throwable -> Laa
            if (r4 != 0) goto L91
            java.util.concurrent.ThreadPoolExecutor r4 = new java.util.concurrent.ThreadPoolExecutor     // Catch: java.lang.Throwable -> Laa
            r6 = 0
            r7 = 2147483647(0x7fffffff, float:NaN)
            r8 = 60
            java.util.concurrent.TimeUnit r10 = java.util.concurrent.TimeUnit.SECONDS     // Catch: java.lang.Throwable -> Laa
            java.util.concurrent.SynchronousQueue r11 = new java.util.concurrent.SynchronousQueue     // Catch: java.lang.Throwable -> Laa
            r11.<init>()     // Catch: java.lang.Throwable -> Laa
            java.lang.String r5 = "OkHttp Dispatcher"
            byte[] r12 = h5.c.f1847a     // Catch: java.lang.Throwable -> Laa
            h5.d r12 = new h5.d     // Catch: java.lang.Throwable -> Laa
            r12.<init>(r5, r0)     // Catch: java.lang.Throwable -> Laa
            r5 = r4
            r5.<init>(r6, r7, r8, r10, r11, r12)     // Catch: java.lang.Throwable -> Laa
            r13.f1649c = r4     // Catch: java.lang.Throwable -> Laa
        L91:
            java.util.concurrent.ThreadPoolExecutor r4 = r13.f1649c     // Catch: java.lang.Throwable -> Laa
            monitor-exit(r13)
            r3.getClass()
            r4.execute(r3)     // Catch: java.util.concurrent.RejectedExecutionException -> L9d java.lang.Throwable -> La9
            int r2 = r2 + 1
            goto L66
        L9d:
            r14 = move-exception
            java.io.InterruptedIOException r15 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> La9
            java.lang.String r0 = "executor rejected"
            r15.<init>(r0)     // Catch: java.lang.Throwable -> La9
            r15.initCause(r14)     // Catch: java.lang.Throwable -> La9
            throw r1     // Catch: java.lang.Throwable -> La9
        La9:
            throw r1
        Laa:
            r14 = move-exception
            monitor-exit(r13)
            throw r14
        Lad:
            return
        Lae:
            r14 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb1
            throw r14     // Catch: java.lang.Throwable -> Lb1
        Lb1:
            r14 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lb1
            throw r14
        Lb4:
            java.lang.AssertionError r14 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r15 = "Call wasn't in-flight!"
            r14.<init>(r15)     // Catch: java.lang.Throwable -> Lbc
            throw r14     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r14 = move-exception
            monitor-exit(r13)     // Catch: java.lang.Throwable -> Lbc
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: g5.k.a(java.util.ArrayDeque, java.lang.Object):void");
    }
}
