package kotlinx.coroutines.flow;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import o.c61;
import o.cr3;
import o.dn7;
import o.g87;
import o.gc6;
import o.gz4;
import o.h87;
import o.hc6;
import o.hz4;
import o.io2;
import o.it3;
import o.jv2;
import o.mo2;
import o.o87;
import o.p87;
import o.xd0;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__ShareKt {
    public static final g87 a(gz4 gz4Var) {
        return new gc6(gz4Var, null);
    }

    public static final dn7 b(hz4 hz4Var) {
        return new hc6(hz4Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x002d, code lost:
        if (r3 == 0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final o.o87 c(o.io2 r7, int r8) {
        /*
            o.yj0$a r0 = o.yj0.s0
            int r0 = r0.a()
            int r0 = o.tb6.c(r8, r0)
            int r0 = r0 - r8
            boolean r1 = r7 instanceof kotlinx.coroutines.flow.internal.ChannelFlow
            if (r1 == 0) goto L3c
            r1 = r7
            kotlinx.coroutines.flow.internal.ChannelFlow r1 = (kotlinx.coroutines.flow.internal.ChannelFlow) r1
            o.io2 r2 = r1.j()
            if (r2 == 0) goto L3c
            o.o87 r7 = new o.o87
            int r3 = r1.b
            r4 = -3
            if (r3 == r4) goto L26
            r4 = -2
            if (r3 == r4) goto L26
            if (r3 == 0) goto L26
            r0 = r3
            goto L34
        L26:
            kotlinx.coroutines.channels.BufferOverflow r4 = r1.c
            kotlinx.coroutines.channels.BufferOverflow r5 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            r6 = 0
            if (r4 != r5) goto L31
            if (r3 != 0) goto L34
        L2f:
            r0 = 0
            goto L34
        L31:
            if (r8 != 0) goto L2f
            r0 = 1
        L34:
            kotlinx.coroutines.channels.BufferOverflow r8 = r1.c
            kotlin.coroutines.CoroutineContext r1 = r1.a
            r7.<init>(r2, r0, r8, r1)
            return r7
        L3c:
            o.o87 r8 = new o.o87
            kotlinx.coroutines.channels.BufferOverflow r1 = kotlinx.coroutines.channels.BufferOverflow.SUSPEND
            kotlin.coroutines.EmptyCoroutineContext r2 = kotlin.coroutines.EmptyCoroutineContext.INSTANCE
            r8.<init>(r7, r0, r1, r2)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__ShareKt.c(o.io2, int):o.o87");
    }

    public static final it3 d(c61 c61Var, CoroutineContext coroutineContext, io2 io2Var, gz4 gz4Var, p87 p87Var, Object obj) {
        CoroutineStart coroutineStart;
        if (cr3.a(p87Var, p87.a.a())) {
            coroutineStart = CoroutineStart.DEFAULT;
        } else {
            coroutineStart = CoroutineStart.UNDISPATCHED;
        }
        return xd0.c(c61Var, coroutineContext, coroutineStart, new FlowKt__ShareKt$launchSharing$1(p87Var, io2Var, gz4Var, obj, null));
    }

    public static final g87 e(g87 g87Var, jv2 jv2Var) {
        return new SubscribedSharedFlow(g87Var, jv2Var);
    }

    public static final g87 f(io2 io2Var, c61 c61Var, p87 p87Var, int i) {
        o87 c = c(io2Var, i);
        gz4 a = h87.a(i, c.b, c.c);
        return new gc6(a, d(c61Var, c.d, c.a, a, p87Var, h87.a));
    }

    public static /* synthetic */ g87 g(io2 io2Var, c61 c61Var, p87 p87Var, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return mo2.R(io2Var, c61Var, p87Var, i);
    }
}
