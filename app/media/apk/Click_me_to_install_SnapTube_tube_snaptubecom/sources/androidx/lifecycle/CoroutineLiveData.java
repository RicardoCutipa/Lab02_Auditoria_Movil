package androidx.lifecycle;

import kotlin.coroutines.CoroutineContext;
import o.cr3;
import o.d61;
import o.dd8;
import o.it3;
import o.jv2;
import o.nn1;
import o.tu2;
import o.xp4;
import o.ys7;
/* loaded from: classes.dex */
public final class CoroutineLiveData extends xp4 {
    public BlockRunner m;

    public CoroutineLiveData(CoroutineContext coroutineContext, long j, jv2 jv2Var) {
        cr3.f(coroutineContext, "context");
        cr3.f(jv2Var, "block");
        this.m = new BlockRunner(this, jv2Var, j, d61.a(nn1.c().q0().plus(coroutineContext).plus(ys7.a((it3) coroutineContext.get(it3.u0)))), new tu2() { // from class: androidx.lifecycle.CoroutineLiveData.1
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m8invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m8invoke() {
                CoroutineLiveData.this.m = null;
            }
        });
    }

    @Override // o.xp4, androidx.lifecycle.LiveData
    public void k() {
        super.k();
        BlockRunner blockRunner = this.m;
        if (blockRunner != null) {
            blockRunner.h();
        }
    }

    @Override // o.xp4, androidx.lifecycle.LiveData
    public void l() {
        super.l();
        BlockRunner blockRunner = this.m;
        if (blockRunner != null) {
            blockRunner.g();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.lifecycle.CoroutineLiveData$clearSource$1
            if (r0 == 0) goto L13
            r0 = r5
            androidx.lifecycle.CoroutineLiveData$clearSource$1 r0 = (androidx.lifecycle.CoroutineLiveData$clearSource$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.lifecycle.CoroutineLiveData$clearSource$1 r0 = new androidx.lifecycle.CoroutineLiveData$clearSource$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            o.dr3.f()
            int r1 = r0.label
            if (r1 == 0) goto L34
            r2 = 1
            if (r1 != r2) goto L2c
            java.lang.Object r0 = r0.L$0
            androidx.lifecycle.CoroutineLiveData r0 = (androidx.lifecycle.CoroutineLiveData) r0
            kotlin.c.b(r5)
            goto L38
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L34:
            kotlin.c.b(r5)
            r0 = r4
        L38:
            r0.getClass()
            o.dd8 r5 = o.dd8.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.lifecycle.CoroutineLiveData.t(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
