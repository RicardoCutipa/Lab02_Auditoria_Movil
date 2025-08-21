package com.tencent.matrix.lifecycle.owners;

import com.tencent.matrix.lifecycle.ReduceOperators;
import kotlin.b;
import o.ag3;
import o.c46;
import o.hj4;
import o.i14;
import o.n46;
import o.op2;
import o.pg3;
import o.tu2;
import o.vu2;
import o.yk3;
import o.z83;
/* loaded from: classes4.dex */
public final class ProcessExplicitBackgroundOwner extends com.tencent.matrix.lifecycle.a implements z83 {
    public static long d;
    public static final ProcessExplicitBackgroundOwner$checkTask$1 e;
    public static final ProcessExplicitBackgroundOwner f;

    /* loaded from: classes4.dex */
    public static final class a extends yk3 implements ag3 {
        public a(vu2 vu2Var, pg3[] pg3VarArr) {
            super(vu2Var, pg3VarArr);
        }

        @Override // o.ag3
        public boolean c() {
            return ag3.a.a(this);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements ag3 {
        @Override // o.ag3
        public boolean c() {
            return ag3.a.a(this);
        }

        @Override // o.ng3
        public void d() {
            ProcessExplicitBackgroundOwner.r(ProcessExplicitBackgroundOwner.f).m();
        }

        @Override // o.ng3
        public void e() {
            ProcessExplicitBackgroundOwner processExplicitBackgroundOwner = ProcessExplicitBackgroundOwner.f;
            ProcessExplicitBackgroundOwner.r(processExplicitBackgroundOwner).n();
            processExplicitBackgroundOwner.n();
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner$checkTask$1] */
    static {
        final long j;
        final ProcessExplicitBackgroundOwner processExplicitBackgroundOwner = new ProcessExplicitBackgroundOwner();
        f = processExplicitBackgroundOwner;
        j = c46.a;
        d = j;
        e = new TimerChecker("Matrix.background.Explicit", j) { // from class: com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner$checkTask$1
            @Override // com.tencent.matrix.lifecycle.owners.TimerChecker
            public boolean h() {
                i14 b2 = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner$checkTask$1$action$uiForeground$2
                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        return Boolean.valueOf(m217invoke());
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final boolean m217invoke() {
                        return n46.b.f();
                    }
                });
                i14 b3 = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner$checkTask$1$action$fgService$2
                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        return Boolean.valueOf(m216invoke());
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final boolean m216invoke() {
                        return op2.f.r();
                    }
                });
                i14 b4 = b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner$checkTask$1$action$visibleWindow$2
                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        return Boolean.valueOf(m218invoke());
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final boolean m218invoke() {
                        return OverlayWindowLifecycleOwner.k.t();
                    }
                });
                if (((Boolean) b2.getValue()).booleanValue()) {
                    hj4.c("Matrix.background.Explicit", "turn OFF for UI foreground", new Object[0]);
                    ProcessExplicitBackgroundOwner.f.n();
                    return false;
                } else if (!((Boolean) b3.getValue()).booleanValue() && !((Boolean) b4.getValue()).booleanValue()) {
                    hj4.c("Matrix.background.Explicit", "turn ON", new Object[0]);
                    ProcessExplicitBackgroundOwner.f.o();
                    return false;
                } else {
                    hj4.c("Matrix.background.Explicit", "turn OFF: fgService=" + ((Boolean) b3.getValue()).booleanValue() + ", visibleView=" + ((Boolean) b4.getValue()).booleanValue() + ", overlay=" + OverlayWindowLifecycleOwner.k.s(), new Object[0]);
                    ProcessExplicitBackgroundOwner.f.n();
                    return true;
                }
            }
        };
        new a(ReduceOperators.d.b(), new pg3[]{n46.b, op2.f, OverlayWindowLifecycleOwner.k}).a(new b());
    }

    public ProcessExplicitBackgroundOwner() {
        super(false, 1, null);
    }

    public static final /* synthetic */ ProcessExplicitBackgroundOwner$checkTask$1 r(ProcessExplicitBackgroundOwner processExplicitBackgroundOwner) {
        return e;
    }

    @Override // com.tencent.matrix.lifecycle.a, o.og3
    public boolean f() {
        if (n46.b.f()) {
            n();
            return false;
        }
        e.i();
        return super.f();
    }
}
